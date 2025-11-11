<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Product Catalog with Filters</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f9f9f9;
      margin: 0;
      padding: 0;
    }

    header {
      background: #222;
      color: white;
      padding: 1rem;
      text-align: center;
    }

    .filters {
      display: flex;
      justify-content: center;
      gap: 1rem;
      background: #fff;
      padding: 1rem;
      box-shadow: 0 2px 4px rgba(0,0,0,0.1);
    }
products {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
      gap: 1rem;
      padding: 1rem;
    }

    .product {
      background: white;
      border-radius: 8px;
      padding: 1rem;
      box-shadow: 0 1px 4px rgba(0,0,0,0.1);
      text-align: center;
    }

    .product img {
      max-width: 100%;
      height: 150px;
      object-fit: cover;
      border-radius: 8px;
    }

    .product h3 {
      margin: 0.5rem 0;
    }
  </style>
</head>
<body>
<header>
    <h1>Product Catalog</h1>
  </header>

  <div class="filters">
    <select id="categoryFilter">
      <option value="all">All Categories</option>
      <option value="electronics">Electronics</option>
      <option value="clothing">Clothing</option>
      <option value="furniture">Furniture</option>
    </select>

    <select id="priceFilter">
      <option value="all">All Prices</option>
      <option value="low">Below $50</option>
      <option value="mid">$50 - $200</option>
      <option value="high">Above $200</option>
    </select>
  </div>

  <div class="products" id="productList"></div>

  <script>
    const products = [
      { name: "Smartphone", category: "electronics", price: 299, img: "https://via.placeholder.com/200x150?text=Smartphone" },
      { name: "T-Shirt", category: "clothing", price: 25, img: "https://via.placeholder.com/200x150?text=T-Shirt" },
      { name: "Laptop", category: "electronics", price: 899, img: "https://via.placeholder.com/200x150?text=Laptop" },
      { name: "Sofa", category: "furniture", price: 450, img: "https://via.placeholder.com/200x150?text=Sofa" },
      { name: "Jacket", category: "clothing", price: 120, img: "https://via.placeholder.com/200x150?text=Jacket" } { name: "Lamp", category: "furniture", price: 35, img: "https://via.placeholder.com/200x150?text=Lamp" },
    ];

    const productList = document.getElementById('productList');
    const categoryFilter = document.getElementById('categoryFilter');
    const priceFilter = document.getElementById('priceFilter');

    function showProducts(filteredProducts) {
      productList.innerHTML = '';
      if (filteredProducts.length === 0) {
        productList.innerHTML = '<p>No products found.</p>';
        return;
      }
      filteredProducts.forEach(p => {
        const div = document.createElement('div');
        div.classList.add('product');
        div.innerHTML = `
          <img src="${p.img}" alt="${p.name}">
          <h3>${p.name}</h3>
          <p>Category: ${p.category}</p>
          <p>Price: $${p.price}</p>
        `;
        productList.appendChild(div);
      });
    }

    function filterProducts() {
      const catValue = categoryFilter.value;
      const priceValue = priceFilter.value;

      let filtered = products.filter(p => {
        let matchCat = catValue === 'all' || p.category === catValue;
let matchPrice = 
          priceValue === 'all' ||
          (priceValue === 'low' && p.price < 50) ||
          (priceValue === 'mid' && p.price >= 50 && p.price <= 200) ||
          (priceValue === 'high' && p.price > 200);
        return matchCat && matchPrice;
      });

      showProducts(filtered);
    }

    categoryFilter.addEventListener('change', filterProducts);
    priceFilter.addEventListener('change', filterProducts);

    // Initial display
    showProducts(products);
  </script>

</body>
</html>