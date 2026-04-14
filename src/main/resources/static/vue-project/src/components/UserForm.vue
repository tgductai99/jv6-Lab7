<template>
  <div>
    <h2>User Form</h2>

    <input v-model="form.username" placeholder="Username" :disabled="isEdit" />
    <input v-model="form.password" placeholder="Password" />
    <input v-model="form.fullname" placeholder="Fullname" />

    <label>
      Enabled:
      <input type="checkbox" v-model="form.enabled" />
    </label>

    <select v-model="form.role">
      <option value="USER">USER</option>
      <option value="ADMIN">ADMIN</option>
    </select>

    <button @click="save">Lưu</button>

    <hr />
    <router-link to="/user">Quay lại</router-link>
  </div>
</template>

<script>
import api from "../api/userApi";

export default {
  data() {
    return {
      form: {
        username: "",
        password: "",
        fullname: "",
        enabled: true,
        role: "USER"
      },
      isEdit: false
    };
  },

  mounted() {
    const id = this.$route.params.id;

    if (id && id !== "new") {
      this.isEdit = true;
      api.getById(id).then(res => (this.form = res.data));
    }
  },

  methods: {
    save() {
      if (!this.isEdit) {
        api.create(this.form)
          .then(() => this.$router.push("/user"));
      } else {
        api.update(this.form.username, this.form)
          .then(() => this.$router.push("/user"));
      }
    }
  }
};
</script>