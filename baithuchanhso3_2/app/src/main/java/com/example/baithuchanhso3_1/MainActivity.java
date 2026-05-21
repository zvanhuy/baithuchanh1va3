package com.example.baithuchanhso3_1;


import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    RecyclerView recyclerViewProduct;
    ArrayList<Product> productList;
    ProductAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewProduct = findViewById(R.id.recyclerViewProduct);

        productList = new ArrayList<>();

        productList.add(new Product("Điện thoại Samsung", "12000000 VNĐ", "Màn hình đẹp, pin khỏe, chụp ảnh tốt"));
        productList.add(new Product("Laptop Dell", "18000000 VNĐ", "Phù hợp học tập, làm việc văn phòng"));
        productList.add(new Product("Tai nghe Bluetooth", "500000 VNĐ", "Âm thanh rõ, kết nối nhanh"));
        productList.add(new Product("Chuột không dây", "250000 VNĐ", "Thiết kế nhỏ gọn, dễ sử dụng"));
        productList.add(new Product("Bàn phím cơ", "850000 VNĐ", "Gõ êm, đèn LED đẹp"));
        productList.add(new Product("Đồng hồ thông minh", "1500000 VNĐ", "Theo dõi sức khỏe và thông báo điện thoại"));
        productList.add(new Product("Máy tính bảng", "7000000 VNĐ", "Màn hình lớn, phù hợp học online"));

        productAdapter = new ProductAdapter(productList);

        recyclerViewProduct.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewProduct.setAdapter(productAdapter);
    }

    public class Product {

        String name;
        String price;
        String description;

        public Product(String name, String price, String description) {
            this.name = name;
            this.price = price;
            this.description = description;
        }
    }

    public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

        ArrayList<Product> list;

        public ProductAdapter(ArrayList<Product> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(MainActivity.this)
                    .inflate(R.layout.item_product, parent, false);

            return new ProductViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
            Product product = list.get(position);

            holder.tvProductName.setText(product.name);
            holder.tvProductPrice.setText("Giá: " + product.price);
            holder.tvProductDescription.setText("Mô tả: " + product.description);

            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Toast.makeText(
                            MainActivity.this,
                            "Bạn đã chọn: " + product.name,
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        public class ProductViewHolder extends RecyclerView.ViewHolder {

            TextView tvProductName;
            TextView tvProductPrice;
            TextView tvProductDescription;

            public ProductViewHolder(@NonNull View itemView) {
                super(itemView);

                tvProductName = itemView.findViewById(R.id.tvProductName);
                tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
                tvProductDescription = itemView.findViewById(R.id.tvProductDescription);
            }
        }
    }
}