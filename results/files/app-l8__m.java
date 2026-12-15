package l8;

import a6.b3;
import a6.r3;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.webkit.ProxyConfig;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.R;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import java.util.ArrayList;
import l8.k;
import p7.f;

/* loaded from: classes7.dex */
public final /* synthetic */ class m implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f69347b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h5.a f69348c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f69349d;
    public final /* synthetic */ Object f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f69350g;

    public /* synthetic */ m(Object obj, h5.a aVar, Object obj2, int i2, int i10) {
        this.f69347b = i10;
        this.f = obj;
        this.f69348c = aVar;
        this.f69350g = obj2;
        this.f69349d = i2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, final int i2) {
        switch (this.f69347b) {
            case 0:
                final k.b bVar = (k.b) this.f;
                bVar.getClass();
                final h5.a aVar = this.f69348c;
                if (aVar.q().get(i2).y() != null && !aVar.q().get(i2).y().isEmpty()) {
                    t8.c.f78949o = aVar.q().get(i2).y();
                }
                if (aVar.q().get(i2).G() != null && !aVar.q().get(i2).G().isEmpty()) {
                    t8.c.f78950p = aVar.q().get(i2).G();
                }
                int u2 = aVar.q().get(i2).u();
                k kVar = k.this;
                if (u2 != 1) {
                    if (aVar.q().get(i2).F() != 1) {
                        CastSession castSession = (CastSession) this.f69350g;
                        if (castSession != null && castSession.c()) {
                            String C = aVar.q().get(i2).C();
                            if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                                String concat = DtbConstants.HTTPS.concat(C);
                                C = (kVar.A.b().f1() == null || !android.support.v4.media.session.i.s(kVar.A, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                            }
                            bVar.d(aVar, castSession, C);
                            break;
                        } else {
                            int Y1 = kVar.A.b().Y1();
                            final int i10 = this.f69349d;
                            h7.e eVar = kVar.A;
                            if (Y1 != 1) {
                                String C2 = aVar.q().get(i2).C();
                                if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                                    String concat2 = DtbConstants.HTTPS.concat(C2);
                                    C2 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                                }
                                if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                                    a7.i.p(C2);
                                }
                                bVar.g(i10, aVar, aVar.q().get(i2), C2);
                                break;
                            } else {
                                final Dialog dialog = new Dialog(kVar.B);
                                WindowManager.LayoutParams g2 = a6.j0.g(b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                                a6.k0.o(dialog, g2);
                                g2.gravity = 80;
                                g2.width = -1;
                                g2.height = -1;
                                LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                                LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                                LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                                LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                                String C3 = aVar.q().get(i2).C();
                                if (!C3.startsWith(ProxyConfig.MATCH_HTTP)) {
                                    String concat3 = DtbConstants.HTTPS.concat(C3);
                                    C3 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
                                }
                                if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                                    a7.i.p(C3);
                                }
                                String str = C3;
                                linearLayout.setOnClickListener(new c7.z1(bVar, str, aVar, dialog, 2));
                                linearLayout2.setOnClickListener(new b7.s0(bVar, str, aVar, dialog, 3));
                                linearLayout4.setOnClickListener(new r3(bVar, str, aVar, dialog, 6));
                                final String str2 = C3;
                                linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: l8.q
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        k.b bVar2 = k.b.this;
                                        bVar2.getClass();
                                        h5.a aVar2 = aVar;
                                        bVar2.g(i10, aVar2, aVar2.q().get(i2), str2);
                                        dialog.hide();
                                    }
                                });
                                dialog.show();
                                dialog.getWindow().setAttributes(g2);
                                dialog.findViewById(R.id.bt_close).setOnClickListener(new b7.p0(dialog, 3));
                                dialog.show();
                                dialog.getWindow().setAttributes(g2);
                                break;
                            }
                        }
                    } else {
                        CastSession c2 = CastContext.e().d().c();
                        kVar.H = new i1.b(kVar.B);
                        h7.e eVar2 = kVar.A;
                        if (eVar2.b().N0() != null && !m4.b.b(eVar2)) {
                            i1.b.e = a6.n0.h(eVar2, kVar.H);
                        }
                        i1.b bVar2 = kVar.H;
                        String str3 = t8.c.k;
                        bVar2.getClass();
                        i1.b.f66269d = str3;
                        i1.b bVar3 = kVar.H;
                        bVar3.f66272b = new i0(bVar, aVar, i2, c2);
                        bVar3.b(aVar.q().get(i2).C());
                        break;
                    }
                } else {
                    Intent intent = new Intent(kVar.B, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", aVar.q().get(i2).C());
                    kVar.B.startActivity(intent);
                    break;
                }
                break;
            default:
                f.a.b bVar4 = (f.a.b) this.f;
                bVar4.getClass();
                String str4 = ((k1.a) ((ArrayList) this.f69350g).get(i2)).f68415c;
                h5.a aVar2 = this.f69348c;
                bVar4.f72925d.c(this.f69349d, aVar2, aVar2.q().get(i2), str4);
                break;
        }
    }
}
