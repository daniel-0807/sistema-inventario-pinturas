import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { ProductService } from '../../services/product';
import { CategoryService } from '../../services/category';
import { Product, Category, ApiResponse } from '../../models/interfaces';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {
  // 📊 PROPIEDADES DEL COMPONENTE
  products: Product[] = [];
  categories: Category[] = [];
  totalProducts = 0;
  totalCategories = 0;
  lowStockProducts: Product[] = [];
  loading = false;
  error = '';

  constructor(
    private productService: ProductService,
    private categoryService: CategoryService
  ) {
    console.log('🏗️ [Dashboard Constructor] - Inicializando componente Dashboard');
  }

  ngOnInit() {
    console.log('🚀 [Dashboard ngOnInit] - Iniciando carga de datos del dashboard');
    this.loadDashboardData();
  }

  loadDashboardData() {
    console.log('📋 [Dashboard loadDashboardData] - Iniciando carga de datos...');
    this.loading = true;
    this.error = '';
    
    // 🔍 CARGAR PRODUCTOS
    console.log('📦 [Dashboard] - Solicitando productos desde la API...');
    this.productService.getAllProducts().subscribe({
      next: (response: ApiResponse<Product[]>) => {
        console.log('✅ [Dashboard - Productos] - Respuesta exitosa:', response);
        this.products = response.data || [];
        this.totalProducts = response.total || this.products.length;
        console.log(`📊 [Dashboard - Productos] - Total productos cargados: ${this.totalProducts}`);
        
        // Calcular productos con margen
        this.calculateProductMetrics();
      },
      error: (error: any) => {
        console.error('❌ [Dashboard - Productos] - ERROR al cargar productos:', error);
        console.error('📋 [Dashboard - Productos] - Detalles del error:', {
          message: error.message,
          status: error.status,
          statusText: error.statusText,
          url: error.url
        });
        this.error = `Error al cargar productos: ${error.message || 'Error desconocido'}`;
        this.products = [];
        this.totalProducts = 0;
      }
    });

    // 🏷️ CARGAR CATEGORÍAS
    console.log('🏷️ [Dashboard] - Solicitando categorías desde la API...');
    this.categoryService.getAllCategories().subscribe({
      next: (response: ApiResponse<Category[]>) => {
        console.log('✅ [Dashboard - Categorías] - Respuesta exitosa:', response);
        this.categories = response.data || [];
        this.totalCategories = response.total || this.categories.length;
        console.log(`📊 [Dashboard - Categorías] - Total categorías cargadas: ${this.totalCategories}`);
      },
      error: (error: any) => {
        console.error('❌ [Dashboard - Categorías] - ERROR al cargar categorías:', error);
        console.error('📋 [Dashboard - Categorías] - Detalles del error:', {
          message: error.message,
          status: error.status,
          statusText: error.statusText,
          url: error.url
        });
        this.error = `Error al cargar categorías: ${error.message || 'Error desconocido'}`;
        this.categories = [];
        this.totalCategories = 0;
      }
    });

    // ⚠️ CARGAR PRODUCTOS CON STOCK BAJO
    console.log('⚠️ [Dashboard] - Solicitando productos con stock bajo...');
    this.productService.getLowStockProducts().subscribe({
      next: (response: ApiResponse<Product[]>) => {
        console.log('✅ [Dashboard - Stock Bajo] - Respuesta exitosa:', response);
        this.lowStockProducts = response.data || [];
        console.log(`📊 [Dashboard - Stock Bajo] - Productos con stock bajo: ${this.lowStockProducts.length}`);
        this.loading = false;
        console.log('🎉 [Dashboard] - Carga de datos completada exitosamente');
      },
      error: (error: any) => {
        console.error('❌ [Dashboard - Stock Bajo] - ERROR al cargar productos con stock bajo:', error);
        console.error('📋 [Dashboard - Stock Bajo] - Detalles del error:', {
          message: error.message,
          status: error.status,
          statusText: error.statusText,
          url: error.url
        });
        this.error = `Error al cargar productos con stock bajo: ${error.message || 'Error desconocido'}`;
        this.lowStockProducts = [];
        this.loading = false;
      }
    });
  }

  private calculateProductMetrics() {
    console.log('🧮 [Dashboard] - Calculando métricas de productos...');
    
    this.products.forEach(product => {
      // Calcular margen de ganancia
      if (product.costPrice && product.salePrice) {
        product.profitMargin = Number(((product.salePrice - product.costPrice) / product.costPrice * 100).toFixed(2));
      }
      
      // Determinar si tiene stock bajo - validar que los valores existan
      if (product.stock !== undefined && product.reorderPoint !== undefined) {
        product.lowStock = product.stock <= product.reorderPoint;
      }
    });
    
    console.log('✅ [Dashboard] - Métricas calculadas exitosamente');
  }

  refreshData() {
    console.log('🔄 [Dashboard refreshData] - Usuario solicitó actualización de datos');
    this.loadDashboardData();
  }

  dismissError() {
    console.log('❌ [Dashboard dismissError] - Usuario cerró mensaje de error');
    this.error = '';
  }

  // 💰 CALCULAR VALOR TOTAL DEL INVENTARIO
  getTotalInventoryValue(): number {
    const total = this.products.reduce((sum, product) => {
      // Validar que salePrice y stock existan antes de calcular
      if (product.salePrice !== undefined && product.stock !== undefined) {
        return sum + (product.salePrice * product.stock);
      }
      return sum;
    }, 0);
    
    console.log(`💰 [Dashboard] - Valor total del inventario: $${total.toFixed(2)}`);
    return total;
  }

  // 📈 OBTENER PRODUCTOS RECIENTES (últimos 5)
  getRecentProducts(): Product[] {
    const recent = this.products.slice(0, 5);
    console.log(`📈 [Dashboard] - Productos recientes obtenidos: ${recent.length}`);
    return recent;
  }

  // 🎨 DETERMINAR CLASE CSS PARA STOCK
  getStockBadgeClass(product: Product): string {
    // Validar que stock y reorderPoint existan
    if (product.stock !== undefined && product.reorderPoint !== undefined) {
      const cssClass = product.stock <= product.reorderPoint ? 'bg-danger' : 'bg-success';
      return cssClass;
    }
    return 'bg-secondary'; // Clase por defecto si no hay datos
  }
}