package a6;

import a6.e2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.webkit.ProxyConfig;
import c7.i0;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.R;
import com.movieblast.data.model.episode.LatestEpisodes;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;

/* loaded from: classes4.dex */
public final /* synthetic */ class o2 implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4168b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4169c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4170d;
    public final /* synthetic */ Object f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4171g;

    public /* synthetic */ o2(Object obj, Object obj2, Object obj3, int i2, int i10) {
        this.f4168b = i10;
        this.f4170d = obj;
        this.f = obj2;
        this.f4171g = obj3;
        this.f4169c = i2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f4168b) {
            case 0:
                e2.e eVar = (e2.e) this.f4170d;
                eVar.getClass();
                h5.a aVar = (h5.a) this.f;
                if (aVar.q().get(i2).y() != null && !aVar.q().get(i2).y().isEmpty()) {
                    t8.c.f78949o = aVar.q().get(i2).y();
                }
                if (aVar.q().get(i2).G() != null && !aVar.q().get(i2).G().isEmpty()) {
                    t8.c.f78950p = aVar.q().get(i2).G();
                }
                int u2 = aVar.q().get(i2).u();
                e2 e2Var = e2.this;
                if (u2 != 1) {
                    if (aVar.q().get(i2).F() != 1) {
                        CastSession castSession = (CastSession) this.f4171g;
                        if (castSession != null && castSession.c()) {
                            eVar.c(aVar, castSession, aVar.q().get(i2).C());
                            break;
                        } else {
                            int Y1 = e2Var.f4028z.b().Y1();
                            int i10 = this.f4169c;
                            if (Y1 != 1) {
                                eVar.f(i10, aVar, aVar.q().get(i2), aVar.q().get(i2).C());
                                break;
                            } else {
                                eVar.e(aVar, i10, aVar.q().get(i2).C());
                                break;
                            }
                        }
                    } else {
                        e2Var.F = new i1.b(e2Var.A);
                        h7.e eVar2 = e2Var.f4028z;
                        if (eVar2.b().N0() != null && !m4.b.b(eVar2)) {
                            i1.b.e = n0.h(eVar2, e2Var.F);
                        }
                        i1.b bVar = e2Var.F;
                        String str = t8.c.k;
                        bVar.getClass();
                        i1.b.f66269d = str;
                        i1.b bVar2 = e2Var.F;
                        bVar2.f66272b = new x3(eVar, aVar, i2);
                        bVar2.b(aVar.q().get(i2).C());
                        break;
                    }
                } else {
                    Intent intent = new Intent(e2Var.A, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", aVar.q().get(i2).C());
                    e2Var.A.startActivity(intent);
                    break;
                }
                break;
            default:
                c7.r0 r0Var = (c7.r0) this.f4170d;
                i0.b bVar3 = r0Var.f7052d;
                int Y12 = c7.i0.this.f6756o.b().Y1();
                c5.b bVar4 = (c5.b) this.f;
                LatestEpisodes latestEpisodes = (LatestEpisodes) this.f4171g;
                int i11 = this.f4169c;
                c7.i0 i0Var = c7.i0.this;
                if (Y12 != 1) {
                    String C = bVar4.e().get(0).q().get(i2).C();
                    if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat = DtbConstants.HTTPS.concat(C);
                        C = (i0Var.f6756o.b().f1() == null || !android.support.v4.media.session.i.s(i0Var.f6756o, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                    }
                    if (i0Var.f6756o.b().f1() != null && android.support.v4.media.session.i.s(i0Var.f6756o, "linkcheck")) {
                        a7.i.p(C);
                    }
                    i0.b.c(i11, bVar3, latestEpisodes, C);
                    break;
                } else {
                    Dialog dialog = new Dialog(i0Var.f6753j);
                    WindowManager.LayoutParams g2 = j0.g(b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                    k0.o(dialog, g2);
                    g2.gravity = 80;
                    g2.width = -1;
                    g2.height = -1;
                    LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                    LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                    LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                    LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                    String C2 = bVar4.e().get(0).q().get(i2).C();
                    boolean startsWith = C2.startsWith(ProxyConfig.MATCH_HTTP);
                    h7.e eVar3 = i0Var.f6756o;
                    if (!startsWith) {
                        String concat2 = DtbConstants.HTTPS.concat(C2);
                        C2 = (eVar3.b().f1() == null || !android.support.v4.media.session.i.s(eVar3, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                    }
                    if (eVar3.b().f1() != null && android.support.v4.media.session.i.s(eVar3, "linkcheck")) {
                        a7.i.p(C2);
                    }
                    String str2 = C2;
                    linearLayout.setOnClickListener(new f0((Object) r0Var, str2, (Object) latestEpisodes, dialog, 2));
                    int i12 = 1;
                    linearLayout2.setOnClickListener(new r3(r0Var, str2, latestEpisodes, dialog, i12));
                    linearLayout4.setOnClickListener(new s3(r0Var, str2, latestEpisodes, dialog, i12));
                    linearLayout3.setOnClickListener(new c7.k(r0Var, latestEpisodes, C2, i11, dialog, 1));
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                    dialog.findViewById(R.id.bt_close).setOnClickListener(new n2(dialog, 3));
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                    break;
                }
                break;
        }
    }
}
