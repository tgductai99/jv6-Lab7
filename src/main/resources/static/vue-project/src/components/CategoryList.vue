<template>
  <div>
    <h2>Category</h2>

    <router-link to="/category/0">Thêm</router-link>
    <hr>
    <table border="1">
      <thead>
        <tr>
          <th>ID</th>
          <th>Tên</th>
          <th></th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="c in categories" :key="c.id">
          <td>{{ c.id }}</td>
          <td>{{ c.name }}</td>
          <td>
            <router-link :to="`/category/${c.id}`">Sửa</router-link>
            <button @click="remove(c.id)">Xóa</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import api from "../api/categoryApi";

export default {
  data() {
    return { categories: [] };
  },

  methods: {
    load() {
      api.getAll().then(res => (this.categories = res.data));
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