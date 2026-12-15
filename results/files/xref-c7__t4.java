package c7;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import c7.w4;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.movieblast.R;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class t4 implements rm.h<c5.b> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LatestEpisodes f7122b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7123c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4.a f7124d;

    public t4(w4.a aVar, LatestEpisodes latestEpisodes, int i2) {
        this.f7124d = aVar;
        this.f7122b = latestEpisodes;
        this.f7123c = i2;
    }

    @Override // rm.h
    public final void onNext(@NotNull c5.b bVar) {
        final c5.b bVar2 = bVar;
        int d10 = bVar2.e().get(0).d();
        w4.a aVar = this.f7124d;
        if (d10 != 1) {
            Context context = w4.this.f7186p;
            Toast.makeText(context, context.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
            return;
        }
        int X1 = w4.this.f7188r.b().X1();
        w4 w4Var = w4.this;
        final LatestEpisodes latestEpisodes = this.f7122b;
        if (X1 == 1) {
            String l4 = a6.w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + latestEpisodes.I() + "&season=" + latestEpisodes.N() + "&episode=" + bVar2.e().get(0).e());
            vt.a.f80298a.e(l4, new Object[0]);
            Intent intent = new Intent(w4Var.f7186p, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", l4);
            w4Var.f7186p.startActivity(intent);
            return;
        }
        int A1 = w4Var.f7188r.b().A1();
        final int i2 = this.f7123c;
        if (A1 == 1) {
            String[] strArr = new String[bVar2.e().get(0).q().size()];
            for (int i10 = 0; i10 < bVar2.e().get(0).q().size(); i10++) {
                strArr[i10] = String.valueOf(bVar2.e().get(0).q().get(i10).D());
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(w4Var.f7186p, R.style.MyAlertDialogTheme);
            builder.setTitle(R.string.source_quality);
            builder.setCancelable(true);
            builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: c7.s4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    t4 t4Var = t4.this;
                    t4Var.getClass();
                    c5.b bVar3 = bVar2;
                    if (bVar3.e().get(0).q().get(i11).y() != null && !bVar3.e().get(0).q().get(i11).y().isEmpty()) {
                        t8.c.f78949o = bVar3.e().get(0).q().get(i11).y();
                    }
                    if (bVar3.e().get(0).q().get(i11).G() != null && !bVar3.e().get(0).q().get(i11).G().isEmpty()) {
                        t8.c.f78950p = bVar3.e().get(0).q().get(i11).G();
                    }
                    w4.a aVar2 = t4Var.f7124d;
                    w4 w4Var2 = w4.this;
                    LatestEpisodes latestEpisodes2 = latestEpisodes;
                    w4Var2.f7192v = latestEpisodes2.D();
                    int u2 = bVar3.e().get(0).q().get(i11).u();
                    w4 w4Var3 = w4.this;
                    if (u2 == 1) {
                        String C = bVar3.e().get(0).q().get(i11).C();
                        Intent intent2 = new Intent(w4Var3.f7186p, (Class<?>) EmbedActivity.class);
                        intent2.putExtra("link", C);
                        w4Var3.f7186p.startActivity(intent2);
                        return;
                    }
                    if (bVar3.e().get(0).q().get(i11).F() == 1) {
                        w4.a.e(aVar2, latestEpisodes2, bVar3.e().get(0).q().get(i11).C());
                        return;
                    }
                    CastSession i12 = a7.h.i(w4Var3.f7186p);
                    if (i12 != null && i12.c()) {
                        String C2 = bVar3.e().get(0).q().get(i11).C();
                        if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat = DtbConstants.HTTPS.concat(C2);
                            C2 = (w4Var3.f7188r.b().f1() == null || !android.support.v4.media.session.i.s(w4Var3.f7188r, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        w4.a.b(aVar2, latestEpisodes2, i12, C2);
                        return;
                    }
                    String C3 = bVar3.e().get(0).q().get(i11).C();
                    if (!C3.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat2 = DtbConstants.HTTPS.concat(C3);
                        C3 = (w4Var3.f7188r.b().f1() == null || !android.support.v4.media.session.i.s(w4Var3.f7188r, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                    }
                    if (w4Var3.f7188r.b().f1() != null && android.support.v4.media.session.i.s(w4Var3.f7188r, "linkcheck")) {
                        a7.i.p(C3);
                    }
                    w4.a.d(aVar2, latestEpisodes2, i2, C3);
                }
            });
            builder.show();
            return;
        }
        if (latestEpisodes.F() != null && !latestEpisodes.F().isEmpty()) {
            t8.c.f78949o = latestEpisodes.F();
        }
        if (latestEpisodes.V() != null && !latestEpisodes.V().isEmpty()) {
            t8.c.f78950p = latestEpisodes.V();
        }
        w4Var.f7192v = latestEpisodes.D();
        if (latestEpisodes.x().equals("1")) {
            String J = latestEpisodes.J();
            Intent intent2 = new Intent(w4Var.f7186p, (Class<?>) EmbedActivity.class);
            intent2.putExtra("link", J);
            w4Var.f7186p.startActivity(intent2);
            return;
        }
        if (latestEpisodes.T() == 1) {
            w4.a.e(aVar, latestEpisodes, latestEpisodes.J());
            return;
        }
        CastSession i11 = a7.h.i(w4Var.f7186p);
        if (i11 == null || !i11.c()) {
            String C = bVar2.e().get(0).q().get(0).C();
            if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(C);
                C = (w4Var.f7188r.b().f1() == null || !android.support.v4.media.session.i.s(w4Var.f7188r, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            if (w4Var.f7188r.b().f1() != null && android.support.v4.media.session.i.s(w4Var.f7188r, "linkcheck")) {
                a7.i.p(C);
            }
            w4.a.d(aVar, latestEpisodes, i2, C);
            return;
        }
        CastSession i12 = a7.h.i(w4Var.f7186p);
        String str = "S0" + latestEpisodes.N() + ExifInterface.LONGITUDE_EAST + latestEpisodes.B() + " : " + latestEpisodes.A();
        MediaMetadata mediaMetadata = new MediaMetadata(1);
        mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", str);
        mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", latestEpisodes.getName());
        mediaMetadata.j1(new WebImage(0, 0, Uri.parse(latestEpisodes.K())));
        ArrayList arrayList = new ArrayList();
        MediaInfo.Builder builder2 = new MediaInfo.Builder(latestEpisodes.J());
        builder2.b(1);
        builder2.f33661c = mediaMetadata;
        builder2.e = arrayList;
        MediaInfo a10 = builder2.a();
        RemoteMediaClient j10 = i12.j();
        if (j10 == null) {
            vt.a.a("TAG").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
            return;
        }
        s7.a b10 = s7.a.b(w4Var.f7186p);
        PopupMenu popupMenu = new PopupMenu(w4Var.f7186p, aVar.f7196b.f74856b);
        popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new k4(aVar, a10, j10));
        popupMenu.show();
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
