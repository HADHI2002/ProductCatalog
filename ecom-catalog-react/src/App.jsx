import { useEffect, useState } from 'react'
import './App.css'
import ProductList from './assets/ProductList';
import CatogoryFilter from './CatogoryFilter';

function App() {
  const [products, setProducts]= useState([]);

  const [categories, setCategories]= useState([]);
  const [selectedCategory, setSelectedCategory]= useState(null);
  const [searchTerm, setSearchTerm]= useState("");
  const [sortOrder, setSortOrder]= useState("asc");

  useEffect(()=>{
    fetch("http://localhost:8082/api/Product")
    .then(response=>response.json())
    .then(data=>setProducts(data));

    fetch("http://localhost:8082/api/Categories")
    .then(response=>response.json())
    .then(data=>setCategories(data));

  },[]);

  const handleSearchChange = (event) =>{
    setSearchTerm(event.target.value);
  }

 const handleSortChange = (event) =>{
    setSortOrder(event.target.value);
  }

  const handleCategorySelect = (categoryId) =>{
    setSelectedCategory(categoryId?Number(categoryId):null);
  }

  return (
    <>
      <div className='container'>
        <h1 className='my-4'>Product Catalog</h1>

        <div className='row align-itemscenter mb-4'>

          <div className='col-md-3 col-lg-12 mb-2'>
            <CatogoryFilter categories={categories} onSelect={handleCategorySelect}/>
          </div>

          <div className='col-md-5 col-sm-12 mb-2'>
            <input 
              type="text"
              className='form-control'
              placeholder='search products...'
              onChange={handleSearchChange}
             />
          </div>

          <div className='col-md-4 col-sm-12 mb-2'>
            <select className='form-control' onChange={handleSortChange}>
              <option value="asc">Sort by price:Low to High</option>
              <option value="desc">Sort by price:High to Low</option>
            </select>
          </div>
        </div>

        <div>
          {products.length ? (
            //Display products
            <ProductList products={products}/>
          ):(
            <p>No products available</p>
          )}
        </div>
      </div>
    </>
  )
}

export default App
