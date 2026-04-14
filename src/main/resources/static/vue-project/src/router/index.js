import { createRouter, createWebHistory } from "vue-router";

import CategoryList from "../components/CategoryList.vue";
import CategoryForm from "../components/CategoryForm.vue";
import ProductList from "../components/ProductList.vue";
import ProductForm from "../components/ProductForm.vue";
import UserList from "../components/UserList.vue";
import UserForm from "../components/UserForm.vue";

const routes = [
  { path: "/", redirect: "/category" },

  { path: "/category", component: CategoryList },
  { path: "/category/:id", component: CategoryForm },

  { path: "/product", component: ProductList },
  { path: "/product/:id", component: ProductForm },

  { path: "/user", component: UserList },
  { path: "/user/:id", component: UserForm }
];

export default createRouter({
  history: createWebHistory(),
  routes
});