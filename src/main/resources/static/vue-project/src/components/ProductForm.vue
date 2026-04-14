<template>
  <div>
    <h2>Product Form</h2>

    <input v-model="form.name" placeholder="Tên" />
    <input v-model="form.price" type="number" placeholder="Giá" />
    <input v-model="form.date" type="date" />

    <select v-model="form.categoryId">
      <option disabled value="">-- Chọn loại --</option>
      <option v-for="c in categories" :key="c.id" :value="c.id">
        {{ c.name }}
      </option>
    </select>

    <button @click="save">Lưu</button>

    <hr />
    <router-link to="/product">Quay lại</router-link>
  </div>
</template>

<script>
import productApi from "../api/productApi";
import categoryApi from "../api/categoryApi";

export default {
  data() {
    return {
      form: {
        id: "",
        name: "",
        price: "",
        date: "",
        categoryId: ""
      },
      categories: []
    };
  },

  methods: {
    load() {
      const id = this.$route.params.id;

      categoryApi.getAll().then(res => {
        this.categories = res.data;
      });

      if (id != 0) {
        productApi.getById(id).then(res => {
          const p = res.data;

          this.form = {
            id: p.id,
            name: p.name,
            price: p.price,
            date: p.date,
            categoryId: p.categoryId
          };
        });
      }
    },

    save() {
      if (!this.form.categoryId) {
        alert("Chọn loại!");
        return;
      }

      const data = {
        name: this.form.name,
        price: this.form.price,
        date: this.form.date,
        categoryId: this.form.categoryId
      };

      if (!this.form.id) {
        productApi.create(data)
          .then(() => this.$router.push("/product"));
      } else {
        productApi.update(this.form.id, data)
          .then(() => this.$router.push("/product"));
      }
    }
  },

  mounted() {
    this.load();
  }
};
</script>