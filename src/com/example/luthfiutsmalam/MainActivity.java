package com.example.luthfiutsmalam;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Locale; 


public class MainActivity extends Activity {

    private EditText etPlatNomor;  
    private EditText etNamaPemilik;  
    
    private RadioGroup rgJenisKendaraan;  
    private TextView tvTotalPajakResult; 
    
    private Button btnHitung;  
    private Button btnClear;  

    private static final String DEFAULT_RESULT_TEXT = "Hasil Perhitungan";
    
    private static final double PAJAK_RODA_DUA = 275000.00;
    private static final double PAJAK_RODA_EMPAT = 3870000.00;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPlatNomor = (EditText) findViewById(R.id.et_plat_nomor);  
        etNamaPemilik = (EditText) findViewById(R.id.et_nama_pemilik);  
        
        rgJenisKendaraan = (RadioGroup) findViewById(R.id.rg_jenis_kendaraan);
        tvTotalPajakResult = (TextView) findViewById(R.id.tv_total_pajak_result);
        
        btnHitung = (Button) findViewById(R.id.btn_hitung);  
        btnClear = (Button) findViewById(R.id.btn_clear);  

        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitungPajak();
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearFields();
            }
        });
        
        tvTotalPajakResult.setText(DEFAULT_RESULT_TEXT);
    }

    private void hitungPajak() {
        
        int checkedRadioButtonId = rgJenisKendaraan.getCheckedRadioButtonId();

        String platNomor = etPlatNomor.getText().toString();
        String namaPemilik = etNamaPemilik.getText().toString();

        if (platNomor.isEmpty() || namaPemilik.isEmpty()) {
            Toast.makeText(this, "Mohon isi Plat Nomor dan Nama Pemilik.", Toast.LENGTH_SHORT).show();
            tvTotalPajakResult.setText(DEFAULT_RESULT_TEXT);
            return;
        }

        Locale localeID = new Locale("in", "ID");
        String formatPola = "Rp %,.2f";
        String hasilTeks;
        double totalPajak;

        if (checkedRadioButtonId == R.id.rb_roda_dua) {
            totalPajak = PAJAK_RODA_DUA;
            hasilTeks = String.format(localeID, formatPola, totalPajak);

        } else if (checkedRadioButtonId == R.id.rb_roda_empat) {
            totalPajak = PAJAK_RODA_EMPAT;
            hasilTeks = String.format(localeID, formatPola, totalPajak);

        } else {
            hasilTeks = "JENIS KENDARAAN BELUM DIPILIH";
            Toast.makeText(this, hasilTeks, Toast.LENGTH_LONG).show();
        }

        tvTotalPajakResult.setText(hasilTeks);
    }

    private void clearFields() {
        
        etPlatNomor.setText("");
        etNamaPemilik.setText("");

        rgJenisKendaraan.clearCheck();

        tvTotalPajakResult.setText("Hasil Perhitungan Telah dikosongkan");

        Toast.makeText(this, "Semua input telah dikosongkan.", Toast.LENGTH_SHORT).show();
    }


@Override
public boolean onCreateOptionsMenu(Menu menu) {
    // Inflate the menu; this adds items to the action bar if it is present.
    getMenuInflater().inflate(R.menu.main, menu);
    return true;
}

}
