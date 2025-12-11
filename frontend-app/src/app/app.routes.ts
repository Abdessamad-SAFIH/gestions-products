import { Routes } from '@angular/router';
import { Product } from './product-component/product-component';
import { Home } from './home-component/home-component';

export const routes: Routes = [
    {path: "home", component: Home},
    {path: "prods", component: Product}
];
