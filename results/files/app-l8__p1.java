package l8;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.webkit.ProxyConfig;
import c7.e2;
import c7.j2;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.local.entity.Media;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.seriedetails.SerieDetailsActivity;
import com.movieblast.util.NativeUtils;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public final class p1 implements rm.h<c5.b> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ History f69378b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Media f69379c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SerieDetailsActivity f69380d;

    public p1(SerieDetailsActivity serieDetailsActivity, History history, Media media) {
        this.f69380d = serieDetailsActivity;
        this.f69378b = history;
        this.f69379c = media;
    }

    public final void b(@NotNull c5.b bVar, String str) {
        MediaMetadata mediaMetadata = new MediaMetadata(1);
        mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", bVar.e().get(0).k());
        mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", bVar.e().get(0).k());
        mediaMetadata.j1(new WebImage(0, 0, Uri.parse(str)));
        MediaInfo.Builder builder = new MediaInfo.Builder(str);
        builder.b(1);
        builder.f33661c = mediaMetadata;
        MediaInfo a10 = builder.a();
        SerieDetailsActivity serieDetailsActivity = this.f69380d;
        CastSession c2 = CastContext.f(serieDetailsActivity).d().c();
        if (c2 == null || !c2.c()) {
            vt.a.a("SerieDetailsActivity").h("showQueuePopup(): not connected to a cast device", new Object[0]);
            return;
        }
        RemoteMediaClient j10 = c2.j();
        if (j10 == null) {
            vt.a.a("SerieDetailsActivity").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
            return;
        }
        s7.a b10 = s7.a.b(serieDetailsActivity);
        PopupMenu popupMenu = new PopupMenu(serieDetailsActivity, serieDetailsActivity.h.X);
        popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new e2(this, a10, 3, j10));
        popupMenu.show();
    }

    @Override // rm.h
    @SuppressLint({"StaticFieldLeak"})
    public final void onNext(@NotNull c5.b bVar) {
        final c5.b bVar2 = bVar;
        SerieDetailsActivity serieDetailsActivity = this.f69380d;
        int A1 = serieDetailsActivity.f58280p.b().A1();
        final Media media = this.f69379c;
        final History history = this.f69378b;
        if (A1 == 1) {
            String[] strArr = new String[bVar2.e().get(0).q().size()];
            for (int i2 = 0; i2 < bVar2.e().get(0).q().size(); i2++) {
                strArr[i2] = String.valueOf(bVar2.e().get(0).q().get(i2).D());
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(serieDetailsActivity, R.style.MyAlertDialogTheme);
            builder.setTitle(R.string.source_quality);
            builder.setCancelable(true);
            builder.setItems(strArr, new DialogInterface.OnClickListener() { // from class: l8.g1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    p1 p1Var = p1.this;
                    p1Var.getClass();
                    c5.b bVar3 = bVar2;
                    int u2 = bVar3.e().get(0).q().get(i10).u();
                    SerieDetailsActivity serieDetailsActivity2 = p1Var.f69380d;
                    if (u2 == 1) {
                        Intent intent = new Intent(serieDetailsActivity2, (Class<?>) EmbedActivity.class);
                        intent.putExtra("link", bVar3.e().get(0).q().get(i10).C());
                        serieDetailsActivity2.startActivity(intent);
                        return;
                    }
                    int F = bVar3.e().get(0).q().get(i10).F();
                    History history2 = history;
                    Media media2 = media;
                    if (F == 1) {
                        i1.b bVar4 = new i1.b(serieDetailsActivity2);
                        bVar4.f66272b = new l1(p1Var, bVar3, history2, media2);
                        bVar4.b(bVar3.e().get(0).q().get(i10).C());
                        return;
                    }
                    CastSession castSession = serieDetailsActivity2.H;
                    if (castSession != null && castSession.c()) {
                        String C = bVar3.e().get(0).q().get(i10).C();
                        if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat = DtbConstants.HTTPS.concat(C);
                            C = (serieDetailsActivity2.f58280p.b().f1() == null || !android.support.v4.media.session.i.s(serieDetailsActivity2.f58280p, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        p1Var.b(bVar3, C);
                        return;
                    }
                    if (serieDetailsActivity2.f58280p.b().Y1() != 1) {
                        SerieDetailsActivity.G(serieDetailsActivity2, history2, bVar3, media2);
                        return;
                    }
                    Dialog dialog = new Dialog(serieDetailsActivity2);
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(R.layout.dialog_bottom_stream);
                    dialog.setCancelable(false);
                    WindowManager.LayoutParams g2 = a6.j0.g(dialog.getWindow(), 0);
                    a6.k0.o(dialog, g2);
                    g2.gravity = 80;
                    g2.width = -1;
                    g2.height = -1;
                    LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                    LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                    LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                    String C2 = bVar3.e().get(0).q().get(i10).C();
                    if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat2 = DtbConstants.HTTPS.concat(C2);
                        C2 = (serieDetailsActivity2.f58280p.b().f1() == null || !android.support.v4.media.session.i.s(serieDetailsActivity2.f58280p, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                    }
                    if (serieDetailsActivity2.f58280p.b().f1() != null && android.support.v4.media.session.i.s(serieDetailsActivity2.f58280p, "linkcheck")) {
                        a7.i.p(C2);
                    }
                    String str = C2;
                    linearLayout.setOnClickListener(new j2(p1Var, bVar3, str, dialog, 5));
                    linearLayout2.setOnClickListener(new a6.a0(p1Var, bVar3, str, dialog, 7));
                    linearLayout3.setOnClickListener(new h1(p1Var, history2, bVar3, media2, dialog, 0));
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                    dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.n(dialog, 7));
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                }
            });
            builder.show();
            return;
        }
        if (bVar2.e().get(0).q().get(0).u() == 1) {
            Intent intent = new Intent(serieDetailsActivity, (Class<?>) EmbedActivity.class);
            intent.putExtra("link", bVar2.e().get(0).q().get(0).C());
            serieDetailsActivity.startActivity(intent);
        } else if (bVar2.e().get(0).q().get(0).F() == 1) {
            i1.b bVar3 = new i1.b(serieDetailsActivity);
            bVar3.f66272b = new o1(this, bVar2);
            bVar3.b(bVar2.e().get(0).q().get(0).C());
        } else {
            CastSession castSession = serieDetailsActivity.H;
            if (castSession == null || !castSession.c()) {
                SerieDetailsActivity.G(serieDetailsActivity, history, bVar2, media);
            } else {
                b(bVar2, bVar2.e().get(0).q().get(0).C());
            }
        }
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
