package es.examrush.android;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import static es.examrush.android.ApiModels.*;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/** Vídeos de soporte: muestra todos los vídeos que devuelve GET /media. */
public class VideosActivity extends AppCompatActivity {
    private LinearLayout rows;
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout page = Ui.page(this); page.addView(Ui.text(this, "Vídeos de soporte"));
        var back = Ui.button(this, "Volver"); page.addView(back); back.setOnClickListener(v -> finish());
        ScrollView scroll = new ScrollView(this); rows = new LinearLayout(this); rows.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(rows, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        page.addView(scroll); setContentView(page); load();
    }
    private void load() {
        rows.removeAllViews(); rows.addView(Ui.text(this, "Cargando…"));
        ApiProgress.enqueue(this, ApiClient.api().videos(), new Callback<>() {
            @Override public void onResponse(Call<List<Video>> call, Response<List<Video>> response) {
                rows.removeAllViews();
                if (!response.isSuccessful() || response.body() == null) { Toast.makeText(VideosActivity.this, Ui.errorMessage(response), Toast.LENGTH_LONG).show(); return; }
                if (response.body().isEmpty()) rows.addView(Ui.text(VideosActivity.this, "Todavía no hay vídeos."));
                for (Video v : response.body()) addVideo(v);
            }
            @Override public void onFailure(Call<List<Video>> call, Throwable error) { Toast.makeText(VideosActivity.this, "No se pudo conectar con la API.", Toast.LENGTH_LONG).show(); }
        });
    }
    private void addVideo(Video v) {
        // La descripción es opcional (en el enunciado hay vídeos sin ella)
        rows.addView(Ui.text(this, v.description != null ? v.description + "\n" + v.video : v.video));
        // Al pulsar se abre el enlace con la app de YouTube o con el navegador
        var watch = Ui.button(this, "Ver vídeo"); rows.addView(watch);
        watch.setOnClickListener(b -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(v.video))));
    }
}
