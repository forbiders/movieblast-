package l8;

import a6.b3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.webkit.ProxyConfig;
import com.amazon.device.ads.DtbConstants;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import java.util.List;
import s8.m;

/* loaded from: classes7.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f69202b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f69203c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f69204d;
    public final /* synthetic */ Object f;

    public /* synthetic */ a(Object obj, Object obj2, int i2, Object obj3) {
        this.f69202b = i2;
        this.f69203c = obj;
        this.f69204d = obj2;
        this.f = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f69202b) {
            case 0:
                k kVar = (k) this.f69203c;
                kVar.getClass();
                List list = (List) this.f69204d;
                int u2 = ((h5.b) list.get(i2)).u();
                Context context = kVar.B;
                if (u2 == 1) {
                    t8.d.d(context, context.getString(R.string.about_no_stream_download));
                    break;
                } else {
                    h7.e eVar = kVar.A;
                    int t2 = eVar.b().t();
                    h5.a aVar = (h5.a) this.f;
                    if (t2 != 1) {
                        if (((h5.b) list.get(i2)).x() != 1) {
                            if (((h5.b) list.get(i2)).F() != 1) {
                                String C = ((h5.b) list.get(i2)).C();
                                if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                                    String concat = DtbConstants.HTTPS.concat(C);
                                    C = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                                }
                                if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                                    a7.i.p(C);
                                }
                                kVar.f(aVar, C, (h5.b) list.get(i2));
                                break;
                            } else {
                                kVar.H = new i1.b(context);
                                if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                                    i1.b.e = a6.n0.h(eVar, kVar.H);
                                }
                                i1.b bVar = kVar.H;
                                String str = t8.c.k;
                                bVar.getClass();
                                i1.b.f66269d = str;
                                i1.b bVar2 = kVar.H;
                                bVar2.f66272b = new j(kVar, aVar, list, i2);
                                bVar2.b(((h5.b) list.get(i2)).C());
                                break;
                            }
                        } else {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((h5.b) list.get(i2)).C())));
                            break;
                        }
                    } else if (((h5.b) list.get(i2)).x() != 1) {
                        if (((h5.b) list.get(i2)).F() != 1) {
                            String C2 = ((h5.b) list.get(i2)).C();
                            if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                                String concat2 = DtbConstants.HTTPS.concat(C2);
                                C2 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                            }
                            if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                                a7.i.p(C2);
                            }
                            kVar.e(aVar, C2, (h5.b) list.get(i2));
                            break;
                        } else {
                            kVar.H = new i1.b(context);
                            if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                                i1.b.e = a6.n0.h(eVar, kVar.H);
                            }
                            i1.b bVar3 = kVar.H;
                            String str2 = t8.c.k;
                            bVar3.getClass();
                            i1.b.f66269d = str2;
                            i1.b bVar4 = kVar.H;
                            bVar4.f66272b = new h(kVar, aVar, list, i2);
                            bVar4.b(((h5.b) list.get(i2)).C());
                            break;
                        }
                    } else {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((h5.b) list.get(i2)).C())));
                        break;
                    }
                }
                break;
            default:
                m.a.d dVar = (m.a.d) this.f69203c;
                dVar.getClass();
                c5.b bVar5 = (c5.b) this.f69204d;
                if (bVar5.e().get(0).q().get(i2).y() != null && !bVar5.e().get(0).q().get(i2).y().isEmpty()) {
                    t8.c.f78949o = bVar5.e().get(0).q().get(i2).y();
                }
                if (bVar5.e().get(0).q().get(i2).G() != null && !bVar5.e().get(0).q().get(i2).G().isEmpty()) {
                    t8.c.f78950p = bVar5.e().get(0).q().get(i2).G();
                }
                int u3 = bVar5.e().get(0).q().get(i2).u();
                m.a aVar2 = m.a.this;
                if (u3 != 1) {
                    int F = bVar5.e().get(0).q().get(i2).F();
                    History history = (History) this.f;
                    if (F != 1) {
                        int Y1 = s8.m.this.f75739t.b().Y1();
                        s8.m mVar = s8.m.this;
                        if (Y1 != 1) {
                            String C3 = bVar5.e().get(0).q().get(i2).C();
                            if (!C3.startsWith(ProxyConfig.MATCH_HTTP)) {
                                String concat3 = DtbConstants.HTTPS.concat(C3);
                                C3 = (mVar.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(mVar.f75739t, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
                            }
                            if (mVar.f75739t.b().f1() != null && android.support.v4.media.session.i.s(mVar.f75739t, "linkcheck")) {
                                a7.i.p(C3);
                            }
                            m.a.c(aVar2, bVar5, history, i2, C3);
                            break;
                        } else {
                            Dialog dialog = new Dialog(mVar.f75738s);
                            WindowManager.LayoutParams g2 = a6.j0.g(b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                            a6.k0.o(dialog, g2);
                            g2.gravity = 80;
                            g2.width = -1;
                            g2.height = -1;
                            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                            String C4 = bVar5.e().get(0).q().get(i2).C();
                            boolean startsWith = C4.startsWith(ProxyConfig.MATCH_HTTP);
                            h7.e eVar2 = mVar.f75739t;
                            if (!startsWith) {
                                String concat4 = DtbConstants.HTTPS.concat(C4);
                                C4 = (eVar2.b().f1() == null || !android.support.v4.media.session.i.s(eVar2, "hmac")) ? NativeUtils.checkSecureEnvi(concat4) : x5.d.a(concat4);
                            }
                            String str3 = C4;
                            if (eVar2.b().f1() != null && android.support.v4.media.session.i.s(eVar2, "linkcheck")) {
                                a7.i.p(str3);
                            }
                            linearLayout.setOnClickListener(new c7.h(dVar, str3, bVar5, dialog, 5));
                            int i10 = 5;
                            linearLayout2.setOnClickListener(new c7.i(dVar, str3, bVar5, dialog, i10));
                            linearLayout4.setOnClickListener(new c7.j(dVar, str3, bVar5, dialog, i10));
                            linearLayout3.setOnClickListener(new s8.x(dVar, bVar5, history, i2, str3, dialog, 2));
                            dialog.show();
                            dialog.getWindow().setAttributes(g2);
                            dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.y(dialog, 7));
                            dialog.show();
                            dialog.getWindow().setAttributes(g2);
                            break;
                        }
                    } else {
                        s8.m mVar2 = s8.m.this;
                        s8.m mVar3 = s8.m.this;
                        mVar2.n = new i1.b(mVar3.f75738s);
                        h7.e eVar3 = mVar3.f75739t;
                        if (eVar3.b().N0() != null && !m4.b.b(eVar3)) {
                            i1.b.e = a6.n0.h(eVar3, mVar3.n);
                        }
                        i1.b bVar6 = mVar3.n;
                        String str4 = t8.c.k;
                        bVar6.getClass();
                        i1.b.f66269d = str4;
                        i1.b bVar7 = mVar3.n;
                        bVar7.f66272b = new s8.h0(dVar, bVar5, history, i2);
                        bVar7.b(bVar5.e().get(0).q().get(i2).C());
                        break;
                    }
                } else {
                    Intent intent = new Intent(s8.m.this.f75738s, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", bVar5.e().get(0).q().get(i2).C());
                    s8.m.this.f75738s.startActivity(intent);
                    break;
                }
                break;
        }
    }
}
