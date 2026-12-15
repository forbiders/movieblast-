package c7;

import android.app.Dialog;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.webkit.ProxyConfig;
import c7.i0;
import com.amazon.device.ads.DtbConstants;
import com.movieblast.R;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.util.NativeUtils;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class r0 implements rm.h<c5.b> {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LatestEpisodes f7050b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7051c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0.b f7052d;

    public r0(i0.b bVar, LatestEpisodes latestEpisodes, int i2) {
        this.f7052d = bVar;
        this.f7050b = latestEpisodes;
        this.f7051c = i2;
    }

    @Override // rm.h
    public final void onNext(@NotNull c5.b bVar) {
        c5.b bVar2 = bVar;
        i0.b bVar3 = this.f7052d;
        int A1 = i0.this.f6756o.b().A1();
        i0 i0Var = i0.this;
        int i2 = this.f7051c;
        LatestEpisodes latestEpisodes = this.f7050b;
        if (A1 == 1) {
            String[] strArr = new String[bVar2.e().get(0).q().size()];
            for (int i10 = 0; i10 < bVar2.e().get(0).q().size(); i10++) {
                strArr[i10] = String.valueOf(bVar2.e().get(0).q().get(i10).D());
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(i0Var.f6753j, R.style.MyAlertDialogTheme);
            builder.setTitle(R.string.source_quality);
            builder.setCancelable(true);
            builder.setItems(strArr, new a6.o2(this, bVar2, latestEpisodes, i2, 1));
            builder.show();
            return;
        }
        if (i0Var.f6756o.b().Y1() != 1) {
            String C = bVar2.e().get(0).q().get(0).C();
            if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                String concat = DtbConstants.HTTPS.concat(C);
                C = (i0Var.f6756o.b().f1() == null || !android.support.v4.media.session.i.s(i0Var.f6756o, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
            }
            if (i0Var.f6756o.b().f1() != null && android.support.v4.media.session.i.s(i0Var.f6756o, "linkcheck")) {
                a7.i.p(C);
            }
            i0.b.c(i2, bVar3, latestEpisodes, C);
            return;
        }
        Dialog dialog = new Dialog(i0Var.f6753j);
        WindowManager.LayoutParams g2 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
        a6.k0.o(dialog, g2);
        g2.gravity = 80;
        g2.width = -1;
        g2.height = -1;
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
        LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
        LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
        LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
        String C2 = bVar2.e().get(0).q().get(0).C();
        if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
            String concat2 = DtbConstants.HTTPS.concat(C2);
            C2 = (i0Var.f6756o.b().f1() == null || !android.support.v4.media.session.i.s(i0Var.f6756o, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
        }
        String str = C2;
        if (i0Var.f6756o.b().f1() != null && android.support.v4.media.session.i.s(i0Var.f6756o, "linkcheck")) {
            a7.i.p(str);
        }
        linearLayout.setOnClickListener(new a6.a0(this, str, latestEpisodes, dialog, 3));
        linearLayout2.setOnClickListener(new a6.b2(this, str, latestEpisodes, dialog, 3));
        linearLayout4.setOnClickListener(new a6.p2(this, str, latestEpisodes, dialog, 1));
        linearLayout3.setOnClickListener(new a6.q2(this, this.f7050b, str, this.f7051c, dialog, 1));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.r2(dialog, 4));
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
