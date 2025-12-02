package com.example.lab3th_nguyenxuanhai;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private EditText etInput;
    private Spinner spinnerFrom;
    private Button btnConvert;
    private LinearLayout resultContainer;
    private TextView tvOriginalValue, tvHaiLy, tvDam, tvKm, tvLy, tvMet, tvYard, tvFoot, tvInch;

    private Map<String, Double> conversionRates;
    private String[] units;
    private DecimalFormat df;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initViews();

        // Initialize conversion rates
        initConversionRates();

        // Setup spinner
        setupSpinner();

        // Set up convert button
        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertAllUnits();
            }
        });
    }

    private void initViews() {
        etInput = findViewById(R.id.etInput);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        btnConvert = findViewById(R.id.btnConvert);
        resultContainer = findViewById(R.id.resultContainer);

        // Initialize all result TextViews
        tvOriginalValue = findViewById(R.id.tvOriginalValue);
        tvHaiLy = findViewById(R.id.tvHaiLy);
        tvDam = findViewById(R.id.tvDam);
        tvKm = findViewById(R.id.tvKm);
        tvLy = findViewById(R.id.tvLy);
        tvMet = findViewById(R.id.tvMet);
        tvYard = findViewById(R.id.tvYard);
        tvFoot = findViewById(R.id.tvFoot);
        tvInch = findViewById(R.id.tvInch);

        df = new DecimalFormat("#,##0.########");
    }

    private void initConversionRates() {
        conversionRates = new HashMap<>();

        // Tỉ lệ chuyển đổi sang mét (đơn vị cơ sở)
        conversionRates.put("Hải lý", 1852.0);
        conversionRates.put("Dặm", 1609.344);
        conversionRates.put("Km", 1000.0);
        conversionRates.put("Lý", 91.44);
        conversionRates.put("Met", 1.0);
        conversionRates.put("Yard", 0.9144);
        conversionRates.put("Foot", 0.3048);
        conversionRates.put("Inch", 0.0254);

        units = new String[]{"Hải lý", "Dặm", "Km", "Lý", "Met", "Yard", "Foot", "Inch"};
    }

    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerFrom.setAdapter(adapter);

        // Set default selection to "Dặm" như trong ảnh bài tập
        spinnerFrom.setSelection(1); // Dặm
    }

    private void convertAllUnits() {
        String inputStr = etInput.getText().toString().trim();

        if (inputStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập giá trị cần chuyển đổi", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double inputValue = Double.parseDouble(inputStr);
            String fromUnit = spinnerFrom.getSelectedItem().toString();

            // Hiển thị giá trị gốc
            String originalText = df.format(inputValue) + " " + fromUnit;
            tvOriginalValue.setText(originalText);

            // Chuyển đổi sang tất cả các đơn vị
            convertAndDisplay(inputValue, fromUnit, "Hải lý", tvHaiLy);
            convertAndDisplay(inputValue, fromUnit, "Dặm", tvDam);
            convertAndDisplay(inputValue, fromUnit, "Km", tvKm);
            convertAndDisplay(inputValue, fromUnit, "Lý", tvLy);
            convertAndDisplay(inputValue, fromUnit, "Met", tvMet);
            convertAndDisplay(inputValue, fromUnit, "Yard", tvYard);
            convertAndDisplay(inputValue, fromUnit, "Foot", tvFoot);
            convertAndDisplay(inputValue, fromUnit, "Inch", tvInch);

            // Hiển thị container kết quả
            resultContainer.setVisibility(View.VISIBLE);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Giá trị nhập vào không hợp lệ", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Có lỗi xảy ra khi chuyển đổi", Toast.LENGTH_SHORT).show();
        }
    }

    private void convertAndDisplay(double inputValue, String fromUnit, String toUnit, TextView textView) {
        if (fromUnit.equals(toUnit)) {
            // Nếu cùng đơn vị, hiển thị giá trị gốc
            textView.setText(df.format(inputValue) + "\n" + toUnit);
        } else {
            // Chuyển đổi qua mét trung gian
            double valueInMeters = inputValue * conversionRates.get(fromUnit);
            double result = valueInMeters / conversionRates.get(toUnit);

            // Định dạng số cho đẹp
            String formattedResult;
            if (result >= 1000) {
                formattedResult = df.format(result);
            } else {
                formattedResult = String.format("%.4f", result).replaceAll("0*$", "").replaceAll("\\.$", "");
            }

            textView.setText(formattedResult + "\n" + toUnit);
        }
    }
}