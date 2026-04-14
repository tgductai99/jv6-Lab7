<template>
  <div>
    <h2>User</h2>

    <router-link to="/user/new">Thêm</router-link>
    <hr>

    <table border="1">
      <thead>
        <tr>
          <th>Username</th>
          <th>Fullname</th>
          <th>Role</th>
          <th>Enabled</th>
          <th></th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="u in users" :key="u.username">
          <td>{{ u.username }}</td>
          <td>{{ u.fullname }}</td>
          <td>{{ u.role }}</td>
          <td>{{ u.enabled }}</td>
          <td>
            <router-link :to="`/user/${u.username}`">Sửa</router-link>
            <button @click="remove(u.username)">Xóa</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import api from "../api/userApi";

export default {
  data() {
    return { users: [] };
  },
  mounted() {
    api.getAll().then(res => (this.users = res.data));
  },
  methods: {
    remove(id) {
      if (confirm("Xóa?")) {
        api.delete(id).then(() => location.reload());
      }
    }
  }
};
</script>