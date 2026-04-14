<template>
  <div>
    <h1>Quản lý hệ thống</h1>

    <router-link to="/category">Category</router-link> |
    <router-link to="/product">Product</router-link> | 
    <router-link to="/user">User</router-link>

    <hr />

    <router-view />
  </div>
</template>