package c7;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import c7.d;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.R;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.player.activities.EmbedActivity;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class s implements rm.h<c5.b> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LatestEpisodes f7079b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.a f7080c;

    public s(d.a aVar, LatestEpisodes latestEpisodes) {
        this.f7080c = aVar;
        this.f7079b = latestEpisodes;
    }

    @Override // rm.h
    public final void onNext(@NotNull c5.b bVar) {
        c5.b bVar2 = bVar;
        int d10 = bVar2.e().get(0).d();
        d.a aVar = this.f7080c;
        if (d10 != 1) {
            Context context = d.this.f6590p;
            Toast.makeText(context, context.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
            return;
        }
        int X1 = d.this.f6592r.b().X1();
        d dVar = d.this;
        LatestEpisodes latestEpisodes = this.f7079b;
        if (X1 == 1) {
            String l4 = a6.w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + latestEpisodes.I() + "&season=" + latestEpisodes.N() + "&episode=" + bVar2.e().get(0).e());
            vt.a.f80298a.e(l4, new Object[0]);
            Intent intent = new Intent(dVar.f6590p, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", l4);
            dVar.f6590p.startActivity(intent);
            return;
        }
        if (dVar.f6592r.b().A1() == 1) {
            String[] strArr = new String[bVar2.e().get(0).q().size()];
            for (int i2 = 0; i2 < bVar2.e().get(0).q().size(); i2++) {
                strArr[i2] = String.valueOf(bVar2.e().get(0).q().get(i2).D());
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(dVar.f6590p, R.style.MyAlertDialogTheme);
            builder.setTitle(R.string.source_quality);
            builder.setCancelable(true);
            builder.setItems(strArr, new o(this, bVar2, 0, latestEpisodes));
            builder.show();
            return;
        }
        if (latestEpisodes.F() != null && !latestEpisodes.F().isEmpty()) {
            t8.c.f78949o = latestEpisodes.F();
        }
        if (latestEpisodes.V() != null && !latestEpisodes.V().isEmpty()) {
            t8.c.f78950p = latestEpisodes.V();
        }
        String J = latestEpisodes.J();
        dVar.f6597w = latestEpisodes.D();
        if (latestEpisodes.x().equals("1")) {
            Intent intent2 = new Intent(dVar.f6590p, (Class<?>) EmbedActivity.class);
            intent2.putExtra("link", J);
            dVar.f6590p.startActivity(intent2);
            return;
        }
        if (latestEpisodes.T() == 1) {
            String C = bVar2.e().get(0).q().get(0).C();
            i1.b bVar3 = new i1.b(dVar.f6590p);
            bVar3.f66272b = new n(aVar, latestEpisodes);
            bVar3.b(C);
            return;
        }
        CastSession i10 = a7.h.i(dVar.f6590p);
        if (i10 != null && i10.c()) {
            d.a.c(aVar, latestEpisodes, latestEpisodes.J());
            return;
        }
        if (dVar.f6592r.b().Y1() != 1) {
            d.a.b(aVar, latestEpisodes, latestEpisodes.J());
            return;
        }
        Dialog dialog = new Dialog(dVar.f6590p);
        WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
        a6.k0.o(dialog, g2);
        g2.gravity = 80;
        g2.width = -1;
        g2.height = -1;
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
        LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
        LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
        LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
        linearLayout.setOnClickListener(new p(this, latestEpisodes, 0, dialog));
        linearLayout2.setOnClickListener(new q(this, latestEpisodes, dialog, 0));
        linearLayout4.setOnClickListener(new b7.m0(this, latestEpisodes, 1, dialog));
        linearLayout3.setOnClickListener(new r(this, latestEpisodes, dialog, 0));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new b7.i0(dialog, 4));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    @Override // rm.h
    public final void onComplete() {
    }

    @Override // rm.h
    public final void a(@NotNull sm.b bVar) {
    }

    @Override // rm.h
    public final void onError(@NotNull Throwable th2) {
    }
}
