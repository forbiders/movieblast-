package c7;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.webkit.ProxyConfig;
import c7.n2;
import com.amazon.device.ads.DtbConstants;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.movieblast.R;
import com.movieblast.data.local.entity.Media;
import com.movieblast.data.model.featureds.Featured;
import com.movieblast.ui.moviedetails.MovieDetailsActivity;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.ui.splash.SplashActivity;
import com.movieblast.ui.users.PhoneAuthActivity;
import com.movieblast.util.NativeUtils;
import com.tonyodev.fetch2.Request;
import com.xw.repo.BubbleSeekBar;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import p7.j2;
import p7.o1;

/* loaded from: classes4.dex */
public final /* synthetic */ class g1 implements View.OnClickListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6712b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6713c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6714d;

    public /* synthetic */ g1(int i2, Object obj, Object obj2) {
        this.f6712b = i2;
        this.f6713c = obj;
        this.f6714d = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f6712b) {
            case 0:
                n2.a aVar = (n2.a) this.f6713c;
                n2 n2Var = n2.this;
                if (n2Var.f6908u.b().M0() != 1 || n2Var.f6911x.b().a() != null) {
                    a6.m0.f(n2Var.f6912y.f74036j.G(String.valueOf(((Featured) this.f6714d).s()), n2Var.f6908u.b().Q()).f(jn.a.f68260b)).b(new x2(aVar));
                    break;
                } else {
                    Toast.makeText(n2Var.f6910w, R.string.you_must_be_logged_in_to_watch_the_stream, 0).show();
                    break;
                }
            case 1:
                final MovieDetailsActivity movieDetailsActivity = (MovieDetailsActivity) this.f6713c;
                if (movieDetailsActivity.f57897w.b().a() != null) {
                    final Dialog dialog = new Dialog(movieDetailsActivity);
                    dialog.requestWindowFeature(1);
                    dialog.setContentView(R.layout.dialog_review);
                    dialog.setCancelable(true);
                    WindowManager.LayoutParams g2 = a6.j0.g(dialog.getWindow(), 0);
                    a6.k0.o(dialog, g2);
                    g2.gravity = 80;
                    g2.width = -1;
                    g2.height = -1;
                    TextView textView = (TextView) dialog.findViewById(R.id.movietitle);
                    TextView textView2 = (TextView) dialog.findViewById(R.id.userRating);
                    final BubbleSeekBar bubbleSeekBar = (BubbleSeekBar) dialog.findViewById(R.id.storySeekbar);
                    final BubbleSeekBar bubbleSeekBar2 = (BubbleSeekBar) dialog.findViewById(R.id.caractersSeekbar);
                    final BubbleSeekBar bubbleSeekBar3 = (BubbleSeekBar) dialog.findViewById(R.id.mottionsdesginSeekbar);
                    final BubbleSeekBar bubbleSeekBar4 = (BubbleSeekBar) dialog.findViewById(R.id.musicSeekbar);
                    bubbleSeekBar3.setVisibility(8);
                    final Media media = (Media) this.f6714d;
                    textView.setText(media.p0());
                    bubbleSeekBar.setOnProgressChangedListener(new i7.c0(textView2, bubbleSeekBar, bubbleSeekBar2, bubbleSeekBar3, bubbleSeekBar4));
                    bubbleSeekBar2.setOnProgressChangedListener(new i7.d0(textView2, bubbleSeekBar, bubbleSeekBar2, bubbleSeekBar3, bubbleSeekBar4));
                    bubbleSeekBar3.setOnProgressChangedListener(new i7.e0(textView2, bubbleSeekBar, bubbleSeekBar2, bubbleSeekBar3, bubbleSeekBar4));
                    bubbleSeekBar4.setOnProgressChangedListener(new i7.h(textView2, bubbleSeekBar, bubbleSeekBar2, bubbleSeekBar3, bubbleSeekBar4));
                    Button button = (Button) dialog.findViewById(R.id.view_report);
                    dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.c1(dialog, 9));
                    button.setOnClickListener(new View.OnClickListener() { // from class: i7.d
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            int i2 = MovieDetailsActivity.O;
                            MovieDetailsActivity movieDetailsActivity2 = MovieDetailsActivity.this;
                            movieDetailsActivity2.getClass();
                            Media media2 = media;
                            float C0 = media2.C0();
                            BubbleSeekBar bubbleSeekBar5 = bubbleSeekBar;
                            BubbleSeekBar bubbleSeekBar6 = bubbleSeekBar2;
                            BubbleSeekBar bubbleSeekBar7 = bubbleSeekBar3;
                            BubbleSeekBar bubbleSeekBar8 = bubbleSeekBar4;
                            Dialog dialog2 = dialog;
                            if (C0 == 0.0f) {
                                double round = Math.round(t8.u.i(bubbleSeekBar5.getProgressFloat(), bubbleSeekBar6.getProgressFloat(), bubbleSeekBar7.getProgressFloat(), bubbleSeekBar8.getProgressFloat(), true)) / 2;
                                if (movieDetailsActivity2.f57897w.b().a() == null) {
                                    t8.u.a(movieDetailsActivity2, movieDetailsActivity2.getString(R.string.review_require_login));
                                    return;
                                }
                                movieDetailsActivity2.n.f74021a.I0(media2.getId(), round, "movie").f(jn.a.f68261c).d(qm.b.a()).b(new j(movieDetailsActivity2, dialog2, media2));
                                return;
                            }
                            double round2 = Math.round(t8.u.i(bubbleSeekBar5.getProgressFloat(), bubbleSeekBar6.getProgressFloat(), bubbleSeekBar7.getProgressFloat(), bubbleSeekBar8.getProgressFloat(), true) + movieDetailsActivity2.B.C0()) / 2;
                            if (movieDetailsActivity2.f57897w.b().a() == null) {
                                t8.u.a(movieDetailsActivity2, movieDetailsActivity2.getString(R.string.review_require_login));
                                return;
                            }
                            movieDetailsActivity2.n.f74021a.I0(movieDetailsActivity2.B.getId(), round2, "movie").f(jn.a.f68261c).d(qm.b.a()).b(new i(movieDetailsActivity2, dialog2, media2));
                        }
                    });
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                    dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.n2(dialog, 5));
                    dialog.show();
                    dialog.getWindow().setAttributes(g2);
                    break;
                } else {
                    Toast.makeText(movieDetailsActivity, movieDetailsActivity.getText(R.string.review_require_login), 0).show();
                    break;
                }
            case 2:
                SplashActivity context = (SplashActivity) this.f6713c;
                if (context.f58324c.b().K0() != 1) {
                    if (context.f58324c.b().V1() != null && !context.f58324c.b().V1().isEmpty()) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(context.f58324c.b().V1())));
                        break;
                    } else {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(context.getString(R.string.yobex))));
                        break;
                    }
                } else {
                    String str = context.f58324c.b().v() + "-v" + context.f58324c.b().Y0().replaceAll("\\s+", "") + ".apk";
                    File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                    if (externalFilesDir == null) {
                        externalFilesDir = context.getFilesDir();
                    } else if (!externalFilesDir.exists()) {
                        externalFilesDir.mkdirs();
                    }
                    String absolutePath = new File(externalFilesDir, str).getAbsolutePath();
                    if (context.f58332p == null) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Context appContext = context.getApplicationContext();
                        xg.j jVar = fh.b.h;
                        com.tonyodev.fetch2.b bVar = fh.b.f65020b;
                        gh.f fVar = fh.b.f65025j;
                        xg.e eVar = fh.b.f65024i;
                        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                        Intrinsics.checkNotNullParameter(appContext, "context");
                        gh.b bVar2 = new gh.b(appContext, appContext.getFilesDir().getAbsoluteFile() + "/_fetchData/temp");
                        xg.k kVar = fh.b.f;
                        if (fVar instanceof gh.f) {
                            fVar.f65506a = false;
                            if (Intrinsics.a(fVar.f65507b, "fetch2")) {
                                Intrinsics.checkNotNullParameter("LibGlobalFetchLib", "<set-?>");
                                fVar.f65507b = "LibGlobalFetchLib";
                            }
                        } else {
                            fVar.f65506a = false;
                        }
                        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                        context.f58332p = xg.b.a(new xg.c(appContext, "LibGlobalFetchLib", 3, 100L, jVar, bVar, fVar, true, true, eVar, true, bVar2, kVar, 300000L, true, -1, true));
                    }
                    Request request = new Request(context.f58324c.b().V1(), absolutePath);
                    com.tonyodev.fetch2.c cVar = com.tonyodev.fetch2.c.f60845d;
                    Intrinsics.checkNotNullParameter(cVar, "<set-?>");
                    request.f = cVar;
                    com.tonyodev.fetch2.b bVar3 = com.tonyodev.fetch2.b.f;
                    Intrinsics.checkNotNullParameter(bVar3, "<set-?>");
                    request.f80732g = bVar3;
                    request.c(3);
                    n8.f fVar2 = new n8.f(context, (s5.l1) this.f6714d);
                    context.getClass();
                    context.f58332p.a(fVar2);
                    context.f58332p.b(request, new androidx.concurrent.futures.a(28), new androidx.concurrent.futures.b(28));
                    break;
                }
            case 3:
                o1.a aVar2 = (o1.a) this.f6713c;
                aVar2.getClass();
                o5.a aVar3 = (o5.a) this.f6714d;
                int d10 = aVar3.d();
                p7.o1 o1Var = p7.o1.this;
                if (d10 != 1) {
                    if (aVar3.m() != 1) {
                        String i2 = aVar3.i();
                        if (!i2.startsWith(ProxyConfig.MATCH_HTTP)) {
                            String concat = DtbConstants.HTTPS.concat(i2);
                            i2 = (o1Var.f73022l.b().f1() == null || !android.support.v4.media.session.i.s(o1Var.f73022l, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                        }
                        String str2 = i2;
                        if (o1Var.f73022l.b().f1() != null && android.support.v4.media.session.i.s(o1Var.f73022l, "linkcheck")) {
                            a7.i.p(str2);
                        }
                        k5.a c2 = k5.a.c(((q7.a) o1Var.f73023m.K()).W(), ((q7.a) o1Var.f73023m.K()).R(), ((q7.a) o1Var.f73023m.K()).V(), ((q7.a) o1Var.f73023m.K()).S(), ((q7.a) o1Var.f73023m.K()).H(), str2, String.valueOf(((q7.a) o1Var.f73023m.K()).Q()), null, null, null, ((q7.a) o1Var.f73023m.K()).p(), ((q7.a) o1Var.f73023m.K()).T(), ((q7.a) o1Var.f73023m.K()).N(), null, Integer.valueOf(((q7.a) o1Var.f73023m.K()).s()), ((q7.a) o1Var.f73023m.K()).p(), ((q7.a) o1Var.f73023m.K()).b0(), aVar3.g(), ((q7.a) o1Var.f73023m.K()).t(), ((q7.a) o1Var.f73023m.K()).O(), ((q7.a) o1Var.f73023m.K()).f73639n0.get(), ((q7.a) o1Var.f73023m.K()).f73641o0.get(), ((q7.a) o1Var.f73023m.K()).P(), ((q7.a) o1Var.f73023m.K()).U(), ((q7.a) o1Var.f73023m.K()).f73642p.get(), ((q7.a) o1Var.f73023m.K()).L(), ((q7.a) o1Var.f73023m.K()).I(), ((q7.a) o1Var.f73023m.K()).f73627g.get());
                        o1Var.f73021j = c2;
                        o1Var.f73023m.e0(c2);
                        ((EasyPlexMainPlayer) o1Var.k).b0();
                        break;
                    } else {
                        i1.b bVar4 = new i1.b(o1Var.f73023m);
                        if (o1Var.f73022l.b().N0() != null && !m4.b.b(o1Var.f73022l)) {
                            i1.b.e = o1Var.f73022l.b().N0();
                        }
                        i1.b.f66269d = t8.c.k;
                        bVar4.f66272b = new p7.n1(aVar2, aVar3);
                        bVar4.b(aVar3.i());
                        break;
                    }
                } else {
                    Intent intent = new Intent(o1Var.f73023m, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", aVar3.i());
                    o1Var.f73023m.startActivity(intent);
                    break;
                }
            case 4:
                j2.b bVar5 = (j2.b) this.f6713c;
                p7.j2 j2Var = p7.j2.this;
                int b1 = j2Var.f72971l.b().b1();
                Media media2 = (Media) this.f6714d;
                h7.g gVar = j2Var.n;
                h7.c cVar2 = j2Var.k;
                h7.e eVar2 = j2Var.f72971l;
                Context context2 = j2Var.f72972m;
                if (b1 != 1) {
                    if (!media2.M().isEmpty()) {
                        if (media2.A0() != 1 || a6.l0.f(cVar2) != 1) {
                            if (eVar2.b().i2() != 1 || media2.A0() == 1 || a6.l0.f(cVar2) != 0) {
                                if (eVar2.b().i2() != 0 || media2.A0() != 0) {
                                    if (a6.l0.f(cVar2) != 1 || media2.A0() != 0) {
                                        t8.d.h(context2);
                                        break;
                                    } else {
                                        j2Var.d(media2);
                                        break;
                                    }
                                } else {
                                    j2Var.d(media2);
                                    break;
                                }
                            } else {
                                bVar5.b(media2);
                                break;
                            }
                        } else {
                            gVar.b();
                            j2Var.d(media2);
                            break;
                        }
                    } else {
                        t8.d.e(context2);
                        break;
                    }
                } else if (media2.y0() != null && !media2.y0().isEmpty()) {
                    if (media2.A0() != 1 || a6.l0.f(cVar2) != 1) {
                        if (!z5.a.a(context2)) {
                            if (eVar2.b().h2() != 1 || media2.A0() == 1 || a6.l0.f(cVar2) != 0) {
                                if (eVar2.b().h2() != 0 || media2.A0() != 0) {
                                    if (a6.l0.f(cVar2) != 1 || media2.A0() != 0) {
                                        t8.d.h(context2);
                                        break;
                                    } else {
                                        j2Var.d(media2);
                                        break;
                                    }
                                } else {
                                    j2Var.d(media2);
                                    break;
                                }
                            } else if (eVar2.b().f1() != null && android.support.v4.media.session.i.s(eVar2, "clickcounter")) {
                                x5.b.b(context2);
                                if (x5.b.f80615a != eVar2.b().K()) {
                                    x5.b.a(context2);
                                    j2Var.d(media2);
                                    break;
                                } else {
                                    bVar5.b(media2);
                                    break;
                                }
                            } else {
                                bVar5.b(media2);
                                break;
                            }
                        } else {
                            j2Var.d(media2);
                            break;
                        }
                    } else {
                        gVar.b();
                        j2Var.d(media2);
                        break;
                    }
                } else {
                    t8.d.e(context2);
                    break;
                }
                break;
            default:
                PhoneAuthActivity phoneAuthActivity = (PhoneAuthActivity) this.f6713c;
                if (phoneAuthActivity.f58461g != null) {
                    Toast.makeText(phoneAuthActivity, R.string.countdown_wait, 0).show();
                    break;
                } else {
                    PhoneAuthProvider.ForceResendingToken forceResendingToken = phoneAuthActivity.f58463j;
                    PhoneAuthOptions.Builder builder = new PhoneAuthOptions.Builder(phoneAuthActivity.h);
                    builder.f40535b = (String) this.f6714d;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    builder.f40536c = Long.valueOf(timeUnit.convert(60L, timeUnit));
                    builder.f = phoneAuthActivity;
                    builder.f40537d = phoneAuthActivity.k;
                    builder.f40538g = forceResendingToken;
                    FirebaseAuth.m(builder.a());
                    break;
                }
        }
    }
}
