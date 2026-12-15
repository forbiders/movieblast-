package c7;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import c7.n2;
import c7.n2.a.h;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.cast.framework.CastSession;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import java.util.Iterator;
import java.util.List;
import s8.m;

/* loaded from: classes4.dex */
public final /* synthetic */ class l1 implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6848b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6849c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6850d;
    public final /* synthetic */ Object f;

    public /* synthetic */ l1(Object obj, Object obj2, int i2, Object obj3) {
        this.f6848b = i2;
        this.f6849c = obj;
        this.f6850d = obj2;
        this.f = obj3;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, final int i2) {
        Object obj = this.f;
        Object obj2 = this.f6850d;
        Object obj3 = this.f6849c;
        switch (this.f6848b) {
            case 0:
                final n2.a aVar = (n2.a) obj3;
                aVar.getClass();
                final Media media = (Media) obj2;
                if (media.h0().get(0).a().get(0).q().get(i2).y() != null && !media.h0().get(0).a().get(0).q().get(i2).y().isEmpty()) {
                    t8.c.f78949o = media.h0().get(0).a().get(0).q().get(i2).y();
                }
                if (media.h0().get(0).a().get(0).q().get(i2).G() != null && !media.h0().get(0).a().get(0).q().get(i2).G().isEmpty()) {
                    t8.c.f78950p = media.h0().get(0).a().get(0).q().get(i2).G();
                }
                final String valueOf = String.valueOf(media.h0().get(0).b());
                final Integer j10 = a6.i0.j(media.h0().get(0).a().get(0));
                final String k = media.h0().get(0).a().get(0).k();
                final String valueOf2 = String.valueOf(media.h0().get(0).a().get(0).i());
                final String d10 = media.h0().get(0).d();
                final String d11 = media.h0().get(0).d();
                final String valueOf3 = String.valueOf(media.h0().get(0).a().get(0).i());
                final String o3 = media.h0().get(0).a().get(0).o();
                final float parseFloat = Float.parseFloat(media.h0().get(0).a().get(0).r());
                final String D = media.h0().get(0).a().get(0).q().get(i2).D();
                StringBuilder q2 = a6.w0.q("S0", d10, ExifInterface.LONGITUDE_EAST);
                q2.append(media.h0().get(0).a().get(0).e());
                q2.append(" : ");
                q2.append(media.h0().get(0).a().get(0).k());
                final String sb2 = q2.toString();
                final String U = media.U();
                final Integer g2 = media.h0().get(0).a().get(0).g();
                final Integer n = media.h0().get(0).a().get(0).n();
                final int z2 = media.h0().get(0).a().get(0).q().get(i2).z();
                media.h0().get(0).a().get(0).q().get(i2).getClass();
                media.h0().get(0).a().get(0).q().get(i2).getClass();
                media.h0().get(0).a().get(0).q().get(i2).getClass();
                Iterator<Genre> it = media.G().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    n2 n2Var = n2.this;
                    if (!hasNext) {
                        if (media.h0().get(0).a().get(0).q().get(i2).u() != 1) {
                            CastSession castSession = (CastSession) obj;
                            if (media.h0().get(0).a().get(0).q().get(i2).F() != 1) {
                                if (castSession != null && castSession.c()) {
                                    String C = media.h0().get(0).a().get(0).q().get(i2).C();
                                    if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                                        String concat = DtbConstants.HTTPS.concat(C);
                                        C = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                                    }
                                    aVar.h(media.h0().get(0).a().get(0), castSession, C, media);
                                    break;
                                } else if (n2Var.f6908u.b().Y1() != 1) {
                                    String C2 = media.h0().get(0).a().get(0).q().get(i2).C();
                                    if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                                        String concat2 = DtbConstants.HTTPS.concat(C2);
                                        C2 = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                                    }
                                    String str = C2;
                                    if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                                        a7.i.p(str);
                                    }
                                    n2Var.f6903p = k5.a.c(media.getId(), null, D, "1", sb2, str, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, Integer.valueOf(media.V()), z2, media.K(), U, g2.intValue(), n.intValue(), n2Var.E, media.getName(), parseFloat, media.h0().get(0).a().get(0).q().get(i2).s(), media.h0().get(0).a().get(0).q().get(i2).r(), media.h0().get(0).a().get(0).q().get(i2).q());
                                    Intent intent = new Intent(n2Var.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                    intent.putExtra("easyplex_media_key", n2Var.f6903p);
                                    intent.putExtra("movie", media);
                                    n2Var.f6910w.startActivity(intent);
                                    break;
                                } else {
                                    final Dialog dialog = new Dialog(n2Var.f6910w);
                                    WindowManager.LayoutParams g9 = a6.j0.g(a6.b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
                                    a6.k0.o(dialog, g9);
                                    g9.gravity = 80;
                                    g9.width = -1;
                                    g9.height = -1;
                                    LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
                                    LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
                                    LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
                                    LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
                                    String C3 = media.h0().get(0).a().get(0).q().get(i2).C();
                                    if (!C3.startsWith(ProxyConfig.MATCH_HTTP)) {
                                        String concat3 = DtbConstants.HTTPS.concat(C3);
                                        C3 = (n2Var.f6908u.b().f1() == null || !android.support.v4.media.session.i.s(n2Var.f6908u, "hmac")) ? NativeUtils.checkSecureEnvi(concat3) : x5.d.a(concat3);
                                    }
                                    final String str2 = C3;
                                    if (n2Var.f6908u.b().f1() != null && android.support.v4.media.session.i.s(n2Var.f6908u, "linkcheck")) {
                                        a7.i.p(str2);
                                    }
                                    int i10 = 0;
                                    linearLayout.setOnClickListener(new z1(aVar, str2, media, dialog, i10));
                                    linearLayout2.setOnClickListener(new a2(aVar, str2, media, dialog, i10));
                                    linearLayout4.setOnClickListener(new a6.f0((Object) aVar, str2, (Object) media, dialog, 3));
                                    linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: c7.b2
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            n2.a aVar2 = n2.a.this;
                                            aVar2.getClass();
                                            Media media2 = media;
                                            String id2 = media2.getId();
                                            Integer valueOf4 = Integer.valueOf(media2.V());
                                            String K = media2.K();
                                            int intValue = g2.intValue();
                                            int intValue2 = n.intValue();
                                            n2 n2Var2 = n2.this;
                                            String str3 = n2Var2.E;
                                            String name = media2.getName();
                                            List<h5.b> q10 = media2.h0().get(0).a().get(0).q();
                                            int i11 = i2;
                                            String s10 = q10.get(i11).s();
                                            String r3 = media2.h0().get(0).a().get(0).q().get(i11).r();
                                            int q11 = media2.h0().get(0).a().get(0).q().get(i11).q();
                                            n2Var2.f6903p = k5.a.c(id2, null, D, "1", sb2, str2, o3, null, j10, d10, valueOf3, valueOf, k, d11, null, valueOf2, valueOf4, z2, K, U, intValue, intValue2, str3, name, parseFloat, s10, r3, q11);
                                            Intent intent2 = new Intent(n2Var2.f6910w, (Class<?>) EasyPlexMainPlayer.class);
                                            intent2.putExtra("easyplex_media_key", n2Var2.f6903p);
                                            intent2.putExtra("movie", media2);
                                            n2Var2.f6910w.startActivity(intent2);
                                            dialog.hide();
                                        }
                                    });
                                    dialog.show();
                                    dialog.getWindow().setAttributes(g9);
                                    dialog.findViewById(R.id.bt_close).setOnClickListener(new b7.i0(dialog, 5));
                                    dialog.show();
                                    dialog.getWindow().setAttributes(g9);
                                    break;
                                }
                            } else {
                                i1.b bVar = n2Var.f6900l;
                                bVar.f66272b = aVar.new h(castSession, media, i2);
                                bVar.b(media.h0().get(0).a().get(0).q().get(i2).C());
                                break;
                            }
                        } else {
                            Intent intent2 = new Intent(n2Var.f6910w, (Class<?>) EmbedActivity.class);
                            intent2.putExtra("link", media.h0().get(0).a().get(0).q().get(i2).C());
                            n2Var.f6910w.startActivity(intent2);
                            break;
                        }
                    } else {
                        n2Var.E = it.next().getName();
                    }
                }
                break;
            default:
                m.a.c cVar = (m.a.c) obj3;
                cVar.getClass();
                c5.b bVar2 = (c5.b) obj2;
                if (bVar2.e().get(0).q().get(i2).y() != null && !bVar2.e().get(0).q().get(i2).y().isEmpty()) {
                    t8.c.f78949o = bVar2.e().get(0).q().get(i2).y();
                }
                if (bVar2.e().get(0).q().get(i2).G() != null && !bVar2.e().get(0).q().get(i2).G().isEmpty()) {
                    t8.c.f78950p = bVar2.e().get(0).q().get(i2).G();
                }
                int u2 = bVar2.e().get(0).q().get(i2).u();
                m.a aVar2 = m.a.this;
                if (u2 != 1) {
                    History history = (History) obj;
                    if (bVar2.e().get(0).q().get(i2).F() != 1) {
                        int Y1 = s8.m.this.f75739t.b().Y1();
                        s8.m mVar = s8.m.this;
                        if (Y1 != 1) {
                            String C4 = bVar2.e().get(0).q().get(i2).C();
                            if (!C4.startsWith(ProxyConfig.MATCH_HTTP)) {
                                String concat4 = DtbConstants.HTTPS.concat(C4);
                                C4 = (mVar.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(mVar.f75739t, "hmac")) ? NativeUtils.checkSecureEnvi(concat4) : x5.d.a(concat4);
                            }
                            if (mVar.f75739t.b().f1() != null && android.support.v4.media.session.i.s(mVar.f75739t, "linkcheck")) {
                                a7.i.p(C4);
                            }
                            m.a.e(aVar2, bVar2, history, i2, C4);
                            break;
                        } else {
                            Dialog dialog2 = new Dialog(mVar.f75738s);
                            WindowManager.LayoutParams g10 = a6.j0.g(a6.b3.d(dialog2, 1, R.layout.dialog_bottom_stream, false), 0);
                            a6.k0.o(dialog2, g10);
                            g10.gravity = 80;
                            g10.width = -1;
                            g10.height = -1;
                            LinearLayout linearLayout5 = (LinearLayout) dialog2.findViewById(R.id.vlc);
                            LinearLayout linearLayout6 = (LinearLayout) dialog2.findViewById(R.id.mxPlayer);
                            LinearLayout linearLayout7 = (LinearLayout) dialog2.findViewById(R.id.easyplexPlayer);
                            LinearLayout linearLayout8 = (LinearLayout) dialog2.findViewById(R.id.webCast);
                            String C5 = bVar2.e().get(0).q().get(i2).C();
                            boolean startsWith = C5.startsWith(ProxyConfig.MATCH_HTTP);
                            h7.e eVar = mVar.f75739t;
                            if (!startsWith) {
                                String concat5 = DtbConstants.HTTPS.concat(C5);
                                C5 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat5) : x5.d.a(concat5);
                            }
                            String str3 = C5;
                            if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                                a7.i.p(str3);
                            }
                            linearLayout5.setOnClickListener(new a2(cVar, str3, bVar2, dialog2, 3));
                            linearLayout6.setOnClickListener(new a6.f0((Object) cVar, str3, (Object) bVar2, dialog2, 8));
                            linearLayout8.setOnClickListener(new a6.r3(cVar, str3, bVar2, dialog2, 9));
                            linearLayout7.setOnClickListener(new s8.x(cVar, bVar2, history, i2, str3, dialog2, 0));
                            dialog2.show();
                            dialog2.getWindow().setAttributes(g10);
                            dialog2.findViewById(R.id.bt_close).setOnClickListener(new a6.y(dialog2, 5));
                            dialog2.show();
                            dialog2.getWindow().setAttributes(g10);
                            break;
                        }
                    } else {
                        s8.m mVar2 = s8.m.this;
                        s8.m mVar3 = s8.m.this;
                        mVar2.n = new i1.b(mVar3.f75738s);
                        h7.e eVar2 = mVar3.f75739t;
                        if (eVar2.b().N0() != null && !m4.b.b(eVar2)) {
                            i1.b.e = a6.n0.h(eVar2, mVar3.n);
                        }
                        i1.b bVar3 = mVar3.n;
                        String str4 = t8.c.k;
                        bVar3.getClass();
                        i1.b.f66269d = str4;
                        i1.b bVar4 = mVar3.n;
                        bVar4.f66272b = new s8.a0(cVar, bVar2, history, i2);
                        bVar4.b(bVar2.e().get(0).q().get(i2).C());
                        break;
                    }
                } else {
                    String C6 = bVar2.e().get(0).q().get(i2).C();
                    int i11 = m.a.f75745d;
                    aVar2.getClass();
                    s8.m mVar4 = s8.m.this;
                    Intent intent3 = new Intent(mVar4.f75738s, (Class<?>) EmbedActivity.class);
                    intent3.putExtra("link", C6);
                    mVar4.f75738s.startActivity(intent3);
                    break;
                }
                break;
        }
    }
}
