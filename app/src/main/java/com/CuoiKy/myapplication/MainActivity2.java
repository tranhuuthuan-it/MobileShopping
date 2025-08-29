package com.CuoiKy.myapplication;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MainActivity2 extends AppCompatActivity {
    TextView txtTenSP;
    GridView gv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        anhXa();
        displayActionBar();
    }
    private void anhXa() {
        txtTenSP = findViewById(R.id.tvTIEUDE01);
        gv=findViewById(R.id.lietkehinh);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        new MenuInflater(this).inflate(R.menu.menu,menu);
        return super.onCreateOptionsMenu(menu);
    }

    private void displayActionBar() {
        ActionBar acb= getSupportActionBar();
        acb.setTitle("Máy Lạnh Mùa Đông");
        acb.setSubtitle("Hữu Thuận & Nhựt Tân");
        acb.setIcon(R.drawable.logo);
        acb.setDisplayHomeAsUpEnabled(true);
        acb.setDisplayShowHomeEnabled(true);
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        if(item.getItemId()==R.id.LG){
            txtTenSP.setText("Máy Lạnh LG");
            displayGridView(1);
        }
        else if (item.getItemId()==R.id.Aqua){
            txtTenSP.setText("Máy Lạnh AQUA");
            displayGridView(2);
        }
        else if (item.getItemId()==R.id.PanaSonic){
            txtTenSP.setText("Máy Lạnh Panasonic");
            displayGridView(3);
        }
        else if (item.getItemId()==R.id.DaiKin){
            txtTenSP.setText("Máy Lạnh DaiKin");
            displayGridView(4);
        }
        else if (item.getItemId()==android.R.id.home){
            finish();
        }
        return super.onContextItemSelected(item);
    }
    private void displayGridView(int i) {
        List<DoiTuong> dsdt= new ArrayList<>();
        switch (i){
            case 1:
                dsdt.add(new DoiTuong(R.drawable.lg1,"Máy lạnh LG Inverter 1.5 HP V13API1", "Giá 13.690.000","Tiết kiệm năng lượng đến 70%, vận hành êm ái hơn nhờ công nghệ Dual Inverter\n" +
                        "Máy lạnh LG sử dụng máy nén Dual Inverter có khả năng tiết kiệm điện năng tiêu thụ đến 70% nhờ dải tần số hoạt động mở rộng hơn.\n"));
                dsdt.add(new DoiTuong(R.drawable.lg5,"Máy lạnh LG Inverter 1.5 HP V13APFP", "Giá 16.890.000","Máy lạnh LG Inverter 1.5 HP V13APFP được trang bị công nghệ Dual Inverter và chế độ kiểm soát năng lượng chủ động Energy Ctrl giúp máy vận hành êm ái, tiết kiệm điện năng và duy trì nhiệt độ ổn định. Trang bị khả năng lọc bụi kháng khuẩn và khử mùi với khả năng tạo ion lọc không khí giúp đảm bảo an toàn sức khỏe cho cả gia đình."));
                dsdt.add(new DoiTuong(R.drawable.lg4,"Máy lạnh LG Inverter 1 HP V10APFP", "Giá 14.590.000","Máy lạnh LG Inverter 1 HP V10APFP là dòng máy lạnh 1 chiều sở hữu công nghệ Dual Inverter và Energy Ctrl tiết kiệm điện năng, khả năng lọc bụi kháng khuẩn và khử mùi với màng lọc dị ứng, màng lọc sơ cấp. Trang bị chức năng tự chẩn đoán lỗi, điều khiển thiết bị từ xa bằng điện thoại có wifi."));
                break;
           case 2:
               dsdt.add(new DoiTuong(R.drawable.aqua4,"Máy lạnh Aqua Inverter 1 HP AQA-KCRV10NB", "Giá 8.990.000","Máy lạnh Aqua Inverter 1 HP AQA-KCRV10NB có công suất 1.0 HP phù hợp phòng có diện tích nhỏ dưới 15m2. Dòng máy lạnh Aqua này có kiểu dáng thanh lịch và rất tinh tế với màu xám bạc lạ mắt. Góp phần tạo cho căn phòng gia đình bạn sự sang trọng, hiện đại hơn."));
               dsdt.add(new DoiTuong(R.drawable.aqua3,"Máy lạnh Aqua Inverter 2 HP AQA-RV18QA", "Giá 13.990.000","Máy lạnh Aqua Inverter 2 HP AQA-RV18QA công suất 2 HP mạnh mẽ, có khả năng hút ẩm, giúp căn phòng luôn khô ráo và giảm thiểu sự khó chịu cho người dùng. Chưa hết, mẫu máy lạnh này còn có thể tự động làm sạch để duy trì độ bền thiết bị và nâng cao hiệu quả làm lạnh."));
               dsdt.add(new DoiTuong(R.drawable.aqua1,"Máy lạnh Aqua Inverter 1 HP AQA-RV9QA", "Giá 8.790.000","Máy lạnh Aqua Inverter 1 HP AQA-RV9QA có thể hút ẩm thông minh, giúp căn phòng luôn khô ráo và mang lại sự thoải mái cho người dùng vào những ngày trời ẩm ướt. Không những thế, máy lạnh còn có thể tự động chẩn đoán lỗi, hỗ trợ người dùng khắc phục lỗi nhanh chóng khi gặp phải."));
               break;
            case 3:
                dsdt.add(new DoiTuong(R.drawable.pana1,"Máy lạnh Panasonic Inverter 1 HP CU/CS-XU9XKH-8", "Giá 11.990.000","Máy lạnh Panasonic Inverter 1 HP CU/CS-XU9XKH-8 thiết kế màu trắng với phần vỏ làm bằng nhựa phủ một lớp nhám. Trên máy không có màn hình hiển thị nhiệt độ.\n" +
                        "Dàn nóng với ống dẫn gas bằng đồng, lá tản nhiệt bằng nhôm có độ bền cao. Với môi chất lạnh R32 mang lại công suất làm mát cao và thân thiện với môi trường.\n"));
                dsdt.add(new DoiTuong(R.drawable.pana2,"Máy lạnh Panasonic Inverter 1.5 HP CU/CS-XU12XKH-8", "Giá 14.990.000",
                        "Với mong muốn bảo vệ gia đình khỏi các bệnh về đường hô hấp, máy lạnh Panasonic cho ra đời công nghệ nanoe™ X để ức chế các loại virus bám trên bề mặt, giúp loại bỏ virus hiệu quả và mang lại môi trường an toàn, lành mạnh.\n"));
                dsdt.add(new DoiTuong(R.drawable.pana3,"Máy lạnh 2 chiều Panasonic Inverter 1.5 HP CU/CS-YZ12WKH-8", "Giá 16.390.000","Máy lạnh 2 chiều 1.5 HP cho mùa hè mát lạnh và mùa đông ấm áp\n" +
                        "Máy lạnh Panasonic 2 chiều cho khả năng làm lạnh những lúc thời tiết nóng bức, và khả năng sưởi ấm khi thời tiết lạnh. Loại máy lạnh này phù hợp với những nơi thời tiết 4 mùa, có mùa đông lạnh như miền Bắc, giúp tiết kiệm chi phí khi không cần trang bị thêm máy sưởi.\n"));
                break;
            case 4:
                dsdt.add(new DoiTuong(R.drawable.daikin01,"Máy lạnh Daikin Inverter 1 HP ATKF25XVMV", "Giá  11.340.000","Máy lạnh Daikin Inverter 1 HP ATKF25XVMV là dòng máy lạnh sở hữu nhiều tính năng hiện đại với công nghệ lọc khí Streamer và Phin lọc Enzyme Blue tích hợp PM2.5 giúp tinh lọc không khí và loại bỏ các vi rút, vi khuẩn, mùi hôi và nấm mốc hiệu quả. Trang bị công nghệ Inverter giúp tiết kiệm điện năng hiệu quả. Dàn nóng được cải tiến nên máy vận hành êm ái đảm bảo giấc ngủ ngon mỗi tối."));
                dsdt.add(new DoiTuong(R.drawable.daikin02,"Máy lạnh Daikin Inverter 1 HP FTKY25WMVMV", "Giá  12.590.000","Máy lạnh Daikin Inverter 1 HP FTKY25WMVMV được trang bị công nghệ tiết kiệm điện Inverter, vận hành êm ái với độ ồn 18/38 dB. Phin lọc bụi kháng khuẩn, khử mùi Enzyme Blue, cùng công nghệ lọc khí Streamer độc quyền loại bỏ vi khuẩn, nấm mốc gây hại. "));
                dsdt.add(new DoiTuong(R.drawable.daikin03,"Máy lạnh Daikin Inverter 1.5 HP ATKF35XVMV", "Giá  13.190.000","Máy lạnh Daikin Inverter 1.5 HP ATKF35XVMV được trang bị nhiều tính năng như tinh lọc không khí hiệu quả với công nghệ lọc khí Streamer và phin lọc Enzyme Blue tích hợp PM2.5 giúp loại bỏ vi rút, vi khuẩn và mùi hiệu quả. Trang bị công nghệ Inverter nên tiết kiệm điện năng hiệu quả với chỉ số hiệu suất năng lượng 5.38. Dàn nóng được cải tiến nên vận hành êm ái, đảm bảo giấc ngủ ngon. "));
                break;

        }
        ////chyaj đến trang liên kết
        MyAdapter adp =new MyAdapter(MainActivity2.this,dsdt);
        gv.setAdapter(adp);
        gv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent it =new Intent(MainActivity2.this, ChiTietDoiTuong.class);
                it.putExtra("vitri",position);
                it.putExtra("dsdt",(Serializable)dsdt);
                startActivity(it);
            }
        });

    }
}