import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { ProductService } from '../services/product-service';

@Component({
  selector: 'app-product',
  imports: [CommonModule],
  templateUrl: './product-component.html',
  styleUrl: './product-component.css'
})
export class Product {
  products : any;

  constructor(private productService:ProductService){}

  ngOnInit() {
    this.getProducts();
  }

  getProducts(){
    this.productService.getAllProducts().subscribe({
      next : resp => {
        this.products = resp;
      },
      error : err => {
        console.log(err);
      }
    });
  }

  handleDelete(product : any){
    let v = confirm('etes vous sure de vouloir supprimer ?')
    if(v==true){
      this.productService.deleteProduct(product).subscribe({
        next : value => {
          this.getProducts();
          console.log("Suppression du produit avec ID:", product.id);
        },
        error : err => {
          console.log(err);
        }
      });
    }
  }
}
