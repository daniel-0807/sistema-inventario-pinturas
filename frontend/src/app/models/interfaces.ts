export interface Product {
  id?: number;
  sku: string;
  name: string;
  description?: string;
  category?: Category;
  unit: string;
  costPrice: number;
  salePrice: number;
  stock: number;
  reorderPoint: number;
  createdAt?: string;
  updatedAt?: string;
  lowStock?: boolean;
  profitMargin?: number;
}

export interface Category {
  id?: number;
  name: string;
  description?: string;
  createdAt?: string;
}

export interface ApiResponse<T> {
  status: 'SUCCESS' | 'ERROR';
  data: T;
  total?: number;
  message?: string;
  searchTerm?: string;
  categoryId?: number;
}

export interface ErrorResponse {
  status: 'ERROR';
  message: string;
  timestamp?: string;
  error?: string;
  path?: string;
}