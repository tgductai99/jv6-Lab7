<template>
  <div>
    <h2>Product</h2>

    <router-link to="/product/0">Thêm</router-link>

    <hr>
    <table border="1">
      <thead>
        <tr>
          <th>ID</th>
          <th>Tên</th>
          <th>Giá</th>
          <th>Loại</th>
          <th></th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="p in products" :key="p.id">
          <td>{{ p.id }}</td>
          <td>{{ p.name }}</td>
          <td>{{ p.price }}</td>
          <td>{{ p.categoryName }}</td>
          <td>
            <router-link :to="`/product/${p.id}`">Sửa</router-link>
            <button @click="remove(p.id)">Xóa</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import api from "../api/productApi";

export default {
  data() {
    return { products: [] };
  },

  methods: {
    load() {
      api.getAll().then(res => (this.products = res.data));
    },

    remove(id) {
      if (confirm("Xóa?")) {
        api.delete(id).then(() => this.load());
      }
    }
  },

  mounted() {
    this.load();
  }
};
</script>