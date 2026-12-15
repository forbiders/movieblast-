package com.applovin.impl;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.webkit.ProxyConfig;
import com.amazon.device.ads.DtbConstants;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.genres.Genre;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import java.util.Iterator;
import p7.c1.a;

/* loaded from: classes2.dex */
public final /* synthetic */ class qv implements DialogInterface.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12593b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12594c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcelable f12595d;

    public /* synthetic */ qv(Object obj, Parcelable parcelable, int i2) {
        this.f12593b = i2;
        this.f12594c = obj;
        this.f12595d = parcelable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.f12593b) {
            case 0:
                ((h4) this.f12594c).a((Uri) this.f12595d, dialogInterface, i2);
                break;
            default:
                p7.c1 c1Var = (p7.c1) this.f12594c;
                c1Var.getClass();
                Media media = (Media) this.f12595d;
                if (media.y0().get(i2).f() != null && !media.y0().get(i2).f().isEmpty()) {
                    t8.c.f78949o = media.y0().get(i2).f();
                }
                if (media.y0().get(i2).n() != null && !media.y0().get(i2).n().isEmpty()) {
                    t8.c.f78950p = media.y0().get(i2).n();
                }
                Iterator<Genre> it = media.G().iterator();
                while (it.hasNext()) {
                    c1Var.f72848p = it.next().getName();
                }
                int d10 = media.y0().get(i2).d();
                Context context = c1Var.f72846m;
                if (d10 != 1) {
                    int m2 = media.y0().get(i2).m();
                    h7.e eVar = c1Var.f72845l;
                    if (m2 != 1) {
                        String i10 = media.y0().get(i2).i();
                        if (!i10.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat = DtbConstants.HTTPS.concat(i10);
                            i10 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        String str = i10;
                        if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                            a7.i.p(str);
                        }
                        k5.a c2 = k5.a.c(media.getId(), null, media.y0().get(i2).l(), "0", media.p0(), str, media.q(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), media.y0().get(i2).g(), media.K(), media.U(), media.H().intValue(), media.i0().intValue(), c1Var.f72848p, null, media.C0(), media.y0().get(i2).c(), media.y0().get(i2).b(), media.y0().get(i2).a());
                        c1Var.getClass();
                        ((EasyPlexMainPlayer) context).d0(c2);
                        break;
                    } else {
                        i1.b bVar = new i1.b(context);
                        if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                            i1.b.e = eVar.b().N0();
                        }
                        i1.b.f66269d = t8.c.k;
                        bVar.f66272b = c1Var.new a(media, i2);
                        bVar.b(media.y0().get(i2).i());
                        break;
                    }
                } else {
                    Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", media.y0().get(i2).i());
                    intent.putExtra("movie", media);
                    context.startActivity(intent);
                    break;
                }
                break;
        }
    }
}
