package b6;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import androidx.lifecycle.Transformations;
import androidx.webkit.ProxyConfig;
import b7.i;
import c7.f4;
import com.amazon.device.ads.DtbConstants;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.credits.Cast;
import com.movieblast.ui.base.BaseActivity;
import com.movieblast.ui.casts.CastDetailsActivity;
import com.movieblast.ui.devices.b;
import com.movieblast.ui.home.HomeFragment;
import com.movieblast.ui.moviedetails.MovieDetailsActivity;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.seriedetails.SerieDetailsActivity;
import com.movieblast.ui.users.UserProfiles;
import com.movieblast.util.NativeUtils;
import kotlin.jvm.internal.Intrinsics;
import p7.a1;
import p7.b1;
import t8.m;
import t8.u;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5805b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5806c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5807d;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f5805b = i2;
        this.f5806c = obj;
        this.f5807d = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = 0;
        Object obj = this.f5807d;
        Object obj2 = this.f5806c;
        switch (this.f5805b) {
            case 0:
                b bVar = (b) obj2;
                bVar.getClass();
                Context context = bVar.f5809i;
                Intent intent = new Intent(context, (Class<?>) CastDetailsActivity.class);
                intent.putExtra("cast", (Cast) obj);
                context.startActivity(intent);
                break;
            case 1:
                HomeFragment homeFragment = (HomeFragment) obj2;
                homeFragment.p((String) obj, Transformations.switchMap(homeFragment.f57849v, new i(homeFragment, i2)));
                break;
            case 2:
                f4 f4Var = (f4) obj2;
                f4Var.getClass();
                Context context2 = f4Var.f6676u;
                Intent intent2 = new Intent(context2, (Class<?>) SerieDetailsActivity.class);
                intent2.putExtra("movie", (Media) obj);
                context2.startActivity(intent2);
                break;
            case 3:
                b.a aVar = (b.a) obj2;
                com.movieblast.ui.devices.b.this.f57664l.f74021a.B0(String.valueOf(((c5.a) obj).b())).f(jn.a.f68261c).d(qm.b.a()).b(new com.movieblast.ui.devices.a(aVar));
                break;
            case 4:
                int i10 = MovieDetailsActivity.O;
                MovieDetailsActivity movieDetailsActivity = (MovieDetailsActivity) obj2;
                movieDetailsActivity.getClass();
                Media media = (Media) obj;
                if (media.W() != null) {
                    String W = media.W();
                    String p02 = media.p0();
                    String q2 = media.q();
                    String s02 = media.s0();
                    if (!movieDetailsActivity.k.getBoolean("wifi_check", false) || !m.b(movieDetailsActivity)) {
                        u.T(movieDetailsActivity, W, p02, q2, movieDetailsActivity.f57887l, s02);
                        break;
                    } else {
                        t8.d.i(movieDetailsActivity);
                        break;
                    }
                } else {
                    u.a(movieDetailsActivity.getApplicationContext(), movieDetailsActivity.getString(R.string.trailer_not_found));
                    break;
                }
                break;
            case 5:
                b1.a aVar2 = (b1.a) obj2;
                aVar2.getClass();
                o5.a aVar3 = (o5.a) obj;
                int d10 = aVar3.d();
                b1 b1Var = b1.this;
                if (d10 != 1) {
                    if (aVar3.m() != 1) {
                        String i11 = aVar3.i();
                        if (!i11.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat = DtbConstants.HTTPS.concat(i11);
                            i11 = (b1Var.f72833l.b().f1() == null || !android.support.v4.media.session.i.s(b1Var.f72833l, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        String str = i11;
                        if (b1Var.f72833l.b().f1() != null && android.support.v4.media.session.i.s(b1Var.f72833l, "linkcheck")) {
                            a7.i.p(str);
                        }
                        k5.a c2 = k5.a.c(((q7.a) b1Var.f72834m.K()).W(), ((q7.a) b1Var.f72834m.K()).R(), ((q7.a) b1Var.f72834m.K()).V(), ((q7.a) b1Var.f72834m.K()).S(), ((q7.a) b1Var.f72834m.K()).H(), str, String.valueOf(((q7.a) b1Var.f72834m.K()).Q()), null, null, null, null, null, null, null, null, null, ((q7.a) b1Var.f72834m.K()).b0(), aVar3.g(), ((q7.a) b1Var.f72834m.K()).t(), ((q7.a) b1Var.f72834m.K()).O(), ((q7.a) b1Var.f72834m.K()).f73639n0.get(), ((q7.a) b1Var.f72834m.K()).f73641o0.get(), ((q7.a) b1Var.f72834m.K()).P(), null, ((q7.a) b1Var.f72834m.K()).f73642p.get(), ((q7.a) b1Var.f72834m.K()).L(), ((q7.a) b1Var.f72834m.K()).I(), ((q7.a) b1Var.f72834m.K()).f73627g.get());
                        b1Var.f72832j = c2;
                        b1Var.f72834m.e0(c2);
                        ((EasyPlexMainPlayer) b1Var.k).b0();
                        break;
                    } else {
                        i1.b bVar2 = new i1.b(b1Var.f72834m);
                        if (b1Var.f72833l.b().N0() != null && !m4.b.b(b1Var.f72833l)) {
                            i1.b.e = b1Var.f72833l.b().N0();
                        }
                        i1.b.f66269d = t8.c.k;
                        bVar2.f66272b = new a1(aVar2, aVar3);
                        bVar2.b(aVar3.i());
                        break;
                    }
                } else {
                    String i12 = aVar3.i();
                    Intent intent3 = new Intent(b1Var.f72834m, (Class<?>) EmbedActivity.class);
                    intent3.putExtra("link", i12);
                    b1Var.f72834m.startActivity(intent3);
                    break;
                }
                break;
            default:
                Boolean bool = Boolean.TRUE;
                com.movieblast.ui.users.b bVar3 = com.movieblast.ui.users.b.this;
                if (!bool.equals(bVar3.f58480m.f73675q.get())) {
                    h7.c cVar = bVar3.k;
                    cVar.getClass();
                    e5.c cVar2 = (e5.c) obj;
                    int intValue = cVar2.b().intValue();
                    SharedPreferences.Editor editor = cVar.f65987b;
                    editor.putInt("profile_id", intValue).commit();
                    editor.putString("profile_name", cVar2.c()).commit();
                    editor.putString("profile_avatar", cVar2.a()).commit();
                    editor.putInt("user_id", cVar2.d().intValue()).commit();
                    editor.apply();
                    bVar3.f58479l.putBoolean("main_account", false).apply();
                    bVar3.f58478j.startActivity(new Intent(bVar3.f58478j, (Class<?>) BaseActivity.class));
                    ((UserProfiles) bVar3.f58478j).finish();
                    break;
                } else {
                    UserProfiles activity = (UserProfiles) bVar3.f58478j;
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    o2.b bVar4 = new o2.b(activity);
                    bVar4.e = true;
                    bVar4.f70971a = p2.a.f72766b;
                    String[] mimeTypes = {"image/png", "image/jpg", "image/jpeg"};
                    Intrinsics.checkNotNullParameter(mimeTypes, "mimeTypes");
                    bVar4.f70972b = mimeTypes;
                    bVar4.f = 1080;
                    bVar4.f70975g = 1920;
                    bVar4.f70973c = 1.0f;
                    bVar4.f70974d = 1.0f;
                    bVar4.e = true;
                    bVar4.a();
                    break;
                }
        }
    }
}
