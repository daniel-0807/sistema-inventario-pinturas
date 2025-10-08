import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProductService } from '../../services/product';
import { CategoryService } from '../../services/category';
import { Product, Category } from '../../models/interfaces';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './dashboard-simple.html',
  styleUrl: './dashboard.scss'
})
export class Dashboard implements OnInit {
  
  // ===== DATOS DE DASHBOARD =====
  products: Product[] = [];
  categories: Category[] = [];
  isLoading = false;
  error = '';
  
  // ===== MÉTRICAS =====
  totalProducts = 0;
  totalCategories = 0;
  lowStockProducts = 0;
  totalInventoryValue = 0;
  
  // ===== MODALES Y FORMULARIOS =====
  showEditModal = false;
  showDeleteModal = false;
  showCreateModal = false;
  editingProduct: Product | null = null;
  deletingProduct: Product | null = null;
  isCreating = false;
  
  // Producto para edición/creación
  productForm: Product = {
    id: 0,
    sku: '',
    name: '',
    description: '',
    category: undefined,
    unit: 'unit',
    costPrice: 0,
    salePrice: 0,
    stock: 0,
    reorderPoint: 0
  };

  constructor(
    private productService: ProductService,
    private categoryService: CategoryService
  ) {}

  ngOnInit(): void {
    console.log('🚀 [Dashboard] Iniciando carga de datos');
    this.loadDashboardData();
  }

  // ===== CARGA DE DATOS =====
  
  loadDashboardData(): void {
    console.log('📊 [Dashboard] Cargando datos del dashboard...');
    this.isLoading = true;
    this.error = '';

    // Cargar productos y categorías en paralelo
    Promise.all([
      this.productService.getAllProducts().toPromise(),
      this.categoryService.getAllCategories().toPromise()
    ]).then(([productsResponse, categoriesResponse]) => {
      console.log('✅ [Dashboard] Respuestas recibidas:', {
        products: productsResponse,
        categories: categoriesResponse
      });

      if (productsResponse?.status === 'SUCCESS' && productsResponse.data) {
        this.products = productsResponse.data;
        console.log('📦 [Dashboard] Productos cargados:', this.products.length);
      }

      if (categoriesResponse?.status === 'SUCCESS' && categoriesResponse.data) {
        this.categories = categoriesResponse.data;
        console.log('🏷️ [Dashboard] Categorías cargadas:', this.categories.length);
      }

      this.calculateMetrics();
      this.isLoading = false;

    }).catch(error => {
      console.error('❌ [Dashboard] Error cargando datos:', error);
      this.error = 'Error al cargar los datos del dashboard';
      this.isLoading = false;
    });
  }

  calculateMetrics(): void {
    console.log('🔢 [Dashboard] Calculando métricas...');
    
    this.totalProducts = this.products.length;
    this.totalCategories = this.categories.length;
    this.lowStockProducts = this.products.filter(p => p.stock <= p.reorderPoint).length;
    this.totalInventoryValue = this.products.reduce((total, product) => {
      return total + (product.costPrice * product.stock);
    }, 0);

    console.log('📊 [Dashboard] Métricas calculadas:', {
      totalProducts: this.totalProducts,
      totalCategories: this.totalCategories,
      lowStockProducts: this.lowStockProducts,
      totalInventoryValue: this.totalInventoryValue
    });
  }

  // ===== FUNCIONES DE EDICIÓN =====
  
  openEditModal(product: Product): void {
    console.log('✏️ [Dashboard] Abriendo modal de edición para:', product.name);
    this.editingProduct = product;
    this.productForm = { ...product }; // Copia del producto
    this.showEditModal = true;
  }

  closeEditModal(): void {
    console.log('❌ [Dashboard] Cerrando modal de edición');
    this.showEditModal = false;
    this.editingProduct = null;
    this.resetForm();
  }

  saveProduct(): void {
    if (!this.editingProduct || !this.productForm.id) {
      console.error('❌ [Dashboard] No hay producto para editar');
      return;
    }

    console.log('💾 [Dashboard] Guardando cambios del producto:', this.productForm);
    this.isLoading = true;

    this.productService.updateProduct(this.productForm.id, this.productForm)
      .subscribe({
        next: (response) => {
          console.log('✅ [Dashboard] Producto actualizado exitosamente:', response);
          this.closeEditModal();
          this.loadDashboardData(); // Recargar datos
        },
        error: (error) => {
          console.error('❌ [Dashboard] Error actualizando producto:', error);
          this.error = 'Error al actualizar el producto';
          this.isLoading = false;
        }
      });
  }

  // ===== FUNCIONES DE ELIMINACIÓN =====
  
  openDeleteModal(product: Product): void {
    console.log('🗑️ [Dashboard] Abriendo modal de eliminación para:', product.name);
    this.deletingProduct = product;
    this.showDeleteModal = true;
  }

  closeDeleteModal(): void {
    console.log('❌ [Dashboard] Cerrando modal de eliminación');
    this.showDeleteModal = false;
    this.deletingProduct = null;
  }

  confirmDelete(): void {
    if (!this.deletingProduct?.id) {
      console.error('❌ [Dashboard] No hay producto para eliminar');
      return;
    }

    console.log('🗑️ [Dashboard] Eliminando producto:', this.deletingProduct.name);
    this.isLoading = true;

    this.productService.deleteProduct(this.deletingProduct.id)
      .subscribe({
        next: (response) => {
          console.log('✅ [Dashboard] Producto eliminado exitosamente:', response);
          this.closeDeleteModal();
          this.loadDashboardData(); // Recargar datos
        },
        error: (error) => {
          console.error('❌ [Dashboard] Error eliminando producto:', error);
          this.error = 'Error al eliminar el producto';
          this.isLoading = false;
        }
      });
  }

  // ===== FUNCIONES DE CREACIÓN =====
  
  openCreateModal(): void {
    console.log('➕ [Dashboard] Abriendo modal de creación de producto');
    this.isCreating = true;
    this.resetForm();
    this.showCreateModal = true;
  }

  closeCreateModal(): void {
    console.log('❌ [Dashboard] Cerrando modal de creación');
    this.showCreateModal = false;
    this.isCreating = false;
    this.resetForm();
  }

  createProduct(): void {
    if (!this.productForm.name || !this.productForm.sku) {
      console.error('❌ [Dashboard] Faltan campos requeridos');
      this.error = 'Por favor completa los campos requeridos (SKU y Nombre)';
      return;
    }

    console.log('➕ [Dashboard] Creando nuevo producto:', this.productForm);
    this.isLoading = true;
    this.error = '';

    // Crear una copia del producto sin el ID para la creación
    const newProduct: Product = {
      sku: this.productForm.sku,
      name: this.productForm.name,
      description: this.productForm.description,
      category: this.productForm.category,
      unit: this.productForm.unit,
      costPrice: this.productForm.costPrice,
      salePrice: this.productForm.salePrice,
      stock: this.productForm.stock,
      reorderPoint: this.productForm.reorderPoint
    };

    this.productService.createProduct(newProduct)
      .subscribe({
        next: (response) => {
          console.log('✅ [Dashboard] Producto creado exitosamente:', response);
          this.closeCreateModal();
          this.loadDashboardData(); // Recargar datos
        },
        error: (error) => {
          console.error('❌ [Dashboard] Error creando producto:', error);
          this.error = error.error?.message || 'Error al crear el producto';
          this.isLoading = false;
        }
      });
  }

  // ===== FUNCIONES AUXILIARES =====
  
  resetForm(): void {
    this.productForm = {
      id: 0,
      sku: '',
      name: '',
      description: '',
      category: undefined,
      unit: 'unit',
      costPrice: 0,
      salePrice: 0,
      stock: 0,
      reorderPoint: 0
    };
  }

  getCategoryName(categoryId: number): string {
    const category = this.categories.find(c => c.id === categoryId);
    return category ? category.name : 'Sin categoría';
  }

  getStockStatus(product: Product): string {
    if (product.stock <= 0) return 'Sin stock';
    if (product.stock <= product.reorderPoint) return 'Stock bajo';
    return 'Normal';
  }

  getStockClass(product: Product): string {
    if (product.stock <= 0) return 'text-danger';
    if (product.stock <= product.reorderPoint) return 'text-warning';
    return 'text-success';
  }
}
