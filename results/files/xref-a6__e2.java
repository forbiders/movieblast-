package a6;

import a6.e2;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.paging.PagedListAdapter;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.ironsource.U3;
import com.movieblast.R;
import com.movieblast.data.local.entity.Download;
import com.movieblast.data.local.entity.Media;
import com.movieblast.ui.animes.AnimeDetailsActivity;
import com.movieblast.ui.downloadmanager.ui.adddownload.AddInitParams;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import i1.b;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import s5.f7;

/* loaded from: classes4.dex */
public final class e2 extends PagedListAdapter<h5.a, e> {
    public static final d J = new d();
    public final Context A;
    public RewardedAd B;
    public final sm.a C;
    public final r5.m D;
    public final h7.g E;
    public i1.b F;
    public final String G;
    public e6.b H;
    public final h7.d I;

    /* renamed from: i, reason: collision with root package name */
    public com.wortise.res.rewarded.RewardedAd f4013i;

    /* renamed from: j, reason: collision with root package name */
    public MaxRewardedAd f4014j;
    public CountDownTimer k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4015l;

    /* renamed from: m, reason: collision with root package name */
    public final String f4016m;
    public final String n;

    /* renamed from: o, reason: collision with root package name */
    public final String f4017o;

    /* renamed from: p, reason: collision with root package name */
    public Download f4018p;

    /* renamed from: q, reason: collision with root package name */
    public final Media f4019q;

    /* renamed from: r, reason: collision with root package name */
    public final String f4020r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f4021s;

    /* renamed from: t, reason: collision with root package name */
    public final String f4022t;

    /* renamed from: u, reason: collision with root package name */
    public final String f4023u;

    /* renamed from: v, reason: collision with root package name */
    public final int f4024v;

    /* renamed from: w, reason: collision with root package name */
    public final String f4025w;

    /* renamed from: x, reason: collision with root package name */
    public final SharedPreferences f4026x;

    /* renamed from: y, reason: collision with root package name */
    public final h7.c f4027y;

    /* renamed from: z, reason: collision with root package name */
    public final h7.e f4028z;

    public class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h5.a f4029a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f4030b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f4031c;

        public a(h5.a aVar, List list, int i2) {
            this.f4029a = aVar;
            this.f4030b = list;
            this.f4031c = i2;
        }

        @Override // i1.b.a
        public final void a(ArrayList<k1.a> arrayList, boolean z2) {
            e2 e2Var = e2.this;
            if (!z2) {
                e2Var.e(this.f4029a, arrayList.get(0).f68415c, (h5.b) this.f4030b.get(this.f4031c));
            } else {
                if (arrayList == null) {
                    Toast.makeText(e2Var.A, "NULL", 0).show();
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    charSequenceArr[i2] = arrayList.get(i2).f68414b;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(e2Var.A, R.style.MyAlertDialogTheme);
                builder.setTitle(e2Var.A.getString(R.string.select_qualities));
                builder.setCancelable(true);
                builder.setItems(charSequenceArr, new d2(this, this.f4029a, arrayList, this.f4030b, this.f4031c));
                builder.show();
            }
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(e2.this.A, "Error", 0).show();
        }
    }

    public class b implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h5.a f4033a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f4034b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f4035c;

        public b(h5.a aVar, List list, int i2) {
            this.f4033a = aVar;
            this.f4034b = list;
            this.f4035c = i2;
        }

        @Override // i1.b.a
        public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
            e2 e2Var = e2.this;
            if (!z2) {
                e2Var.f(this.f4033a, arrayList.get(0).f68415c, (h5.b) this.f4034b.get(this.f4035c));
                return;
            }
            if (arrayList == null) {
                Toast.makeText(e2Var.A, "NULL", 0).show();
                return;
            }
            CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                charSequenceArr[i2] = arrayList.get(i2).f68414b;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(e2Var.A, R.style.MyAlertDialogTheme);
            builder.setTitle(e2Var.A.getString(R.string.select_qualities));
            builder.setCancelable(true);
            final List list = this.f4034b;
            final int i10 = this.f4035c;
            final h5.a aVar = this.f4033a;
            builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: a6.f2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    e2.b bVar = e2.b.this;
                    bVar.getClass();
                    e2.this.f(aVar, ((k1.a) arrayList.get(i11)).f68415c, (h5.b) list.get(i10));
                }
            });
            builder.show();
        }

        @Override // i1.b.a
        public final void onError() {
            Toast.makeText(e2.this.A, "Error", 0).show();
        }
    }

    public class c extends RewardedAdLoadCallback {
        public c() {
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
            e2 e2Var = e2.this;
            e2Var.B = null;
            e2Var.getClass();
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public final void onAdLoaded(@NonNull RewardedAd rewardedAd) {
            e2 e2Var = e2.this;
            e2Var.getClass();
            e2Var.B = rewardedAd;
        }
    }

    public class d extends DiffUtil.ItemCallback<h5.a> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @SuppressLint({"DiffUtilEquals"})
        public final boolean areContentsTheSame(h5.a aVar, @NotNull h5.a aVar2) {
            return aVar.equals(aVar2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(h5.a aVar, h5.a aVar2) {
            return aVar.i().equals(aVar2.i());
        }
    }

    public class e extends RecyclerView.ViewHolder {

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int f4038d = 0;

        /* renamed from: b, reason: collision with root package name */
        public final f7 f4039b;

        public class a extends CountDownTimer {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Dialog f4041a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ h5.a f4042b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ int f4043c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ e f4044d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i2, e eVar, Dialog dialog, h5.a aVar) {
                super(15000L, 1000L);
                this.f4044d = eVar;
                this.f4041a = dialog;
                this.f4042b = aVar;
                this.f4043c = i2;
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                this.f4041a.dismiss();
                e eVar = this.f4044d;
                eVar.h(this.f4042b, this.f4043c);
                e2 e2Var = e2.this;
                e2Var.f4015l = false;
                CountDownTimer countDownTimer = e2Var.k;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                    e2.this.k = null;
                }
            }

            @Override // android.os.CountDownTimer
            @SuppressLint({"SetTextI18n", "SetJavaScriptEnabled"})
            public final void onTick(long j10) {
                e eVar = this.f4044d;
                if (e2.this.f4015l) {
                    return;
                }
                WebView webView = (WebView) this.f4041a.findViewById(R.id.webViewVideoBeforeAds);
                webView.getSettings().setJavaScriptEnabled(true);
                webView.setWebViewClient(new WebViewClient());
                WebSettings settings = webView.getSettings();
                settings.setSupportMultipleWindows(false);
                settings.setJavaScriptCanOpenWindowsAutomatically(false);
                if (e2.this.f4028z.b().j2() == null || e2.this.f4028z.b().j2().isEmpty()) {
                    webView.loadUrl(t8.c.k + U3.i.K);
                } else {
                    webView.loadUrl(e2.this.f4028z.b().j2());
                }
                e2.this.f4015l = true;
            }
        }

        public class b implements b.a {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h5.a f4045a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f4046b;

            public b(h5.a aVar, int i2) {
                this.f4045a = aVar;
                this.f4046b = i2;
            }

            @Override // i1.b.a
            public final void a(final ArrayList<k1.a> arrayList, boolean z2) {
                final int i2 = this.f4046b;
                final h5.a aVar = this.f4045a;
                e eVar = e.this;
                if (!z2) {
                    CastSession i10 = a7.h.i(e2.this.A);
                    if (i10 != null && i10.c()) {
                        eVar.c(aVar, i10, arrayList.get(0).f68415c);
                        return;
                    } else if (e2.this.f4028z.b().Y1() == 1) {
                        eVar.e(aVar, i2, arrayList.get(0).f68415c);
                        return;
                    } else {
                        eVar.f(i2, aVar, aVar.q().get(0), arrayList.get(0).f68415c);
                        return;
                    }
                }
                if (arrayList == null) {
                    Toast.makeText(e2.this.A, "NULL", 0).show();
                    return;
                }
                CharSequence[] charSequenceArr = new CharSequence[arrayList.size()];
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    charSequenceArr[i11] = arrayList.get(i11).f68414b;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(e2.this.A, R.style.MyAlertDialogTheme);
                builder.setTitle(e2.this.A.getString(R.string.select_qualities));
                builder.setCancelable(true);
                builder.setItems(charSequenceArr, new DialogInterface.OnClickListener() { // from class: a6.p3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i12) {
                        e2.e eVar2 = e2.e.this;
                        CastSession i13 = a7.h.i(e2.this.A);
                        h5.a aVar2 = aVar;
                        ArrayList arrayList2 = arrayList;
                        if (i13 != null && i13.c()) {
                            eVar2.c(aVar2, i13, ((k1.a) arrayList2.get(i12)).f68415c);
                            return;
                        }
                        int Y1 = e2.this.f4028z.b().Y1();
                        int i14 = i2;
                        if (Y1 == 1) {
                            eVar2.e(aVar2, i14, ((k1.a) arrayList2.get(i12)).f68415c);
                        } else {
                            eVar2.f(i14, aVar2, aVar2.q().get(0), ((k1.a) arrayList2.get(i12)).f68415c);
                        }
                    }
                });
                builder.show();
            }

            @Override // i1.b.a
            public final void onError() {
                Toast.makeText(e2.this.A, "Error", 0).show();
            }
        }

        public e(@NonNull f7 f7Var) {
            super(f7Var.getRoot());
            this.f4039b = f7Var;
        }

        public final void b(h5.a aVar, int i2) {
            String valueOf = String.valueOf(aVar.i());
            String valueOf2 = String.valueOf(aVar.i());
            String o3 = aVar.o();
            StringBuilder sb2 = new StringBuilder();
            e2 e2Var = e2.this;
            sb2.append(e2Var.f4023u);
            sb2.append(" : S0");
            sb2.append(e2Var.f4017o);
            sb2.append(ExifInterface.LONGITUDE_EAST);
            sb2.append(aVar.e());
            sb2.append(" : ");
            sb2.append(aVar.k());
            e2Var.f4018p = new Download(valueOf, valueOf2, o3, sb2.toString(), aVar.j());
            h7.g gVar = e2Var.E;
            h7.c cVar = e2Var.f4027y;
            int i10 = e2Var.f4024v;
            if (i10 == 1 && l0.f(cVar) == 1) {
                gVar.b();
                h(aVar, i2);
                return;
            }
            Context context = e2Var.A;
            if (z5.a.a(context)) {
                h(aVar, i2);
                return;
            }
            if (aVar.b() == 1) {
                if (i10 == 1 && l0.f(cVar) == 1) {
                    gVar.b();
                    h(aVar, i2);
                    return;
                } else if (l0.f(cVar) == 1 && i10 == 0) {
                    h(aVar, i2);
                    return;
                } else {
                    g(aVar, i2, true);
                    return;
                }
            }
            h7.e eVar = e2Var.f4028z;
            if (eVar.b().h2() != 1 || i10 == 1 || l0.f(cVar) != 0) {
                if (eVar.b().h2() == 0 && i10 == 0) {
                    h(aVar, i2);
                    return;
                } else if (l0.f(cVar) == 1 && i10 == 0) {
                    h(aVar, i2);
                    return;
                } else {
                    t8.d.h(context);
                    return;
                }
            }
            if (eVar.b().x0() != 1) {
                g(aVar, i2, true);
                return;
            }
            Dialog f = a3.f(context, 1, R.layout.episode_webview, false);
            WindowManager.LayoutParams g2 = j0.g(f.getWindow(), 0);
            k0.o(f, g2);
            g2.gravity = 80;
            g2.width = -1;
            g2.height = -1;
            e2Var.k = new a(i2, this, f, aVar).start();
            f.show();
            f.getWindow().setAttributes(g2);
        }

        public final void c(h5.a aVar, CastSession castSession, String str) {
            String k = aVar.k();
            String o3 = aVar.o();
            StringBuilder sb2 = new StringBuilder();
            e2 e2Var = e2.this;
            sb2.append(e2Var.f4023u);
            sb2.append(" : S0");
            sb2.append(e2Var.f4017o);
            sb2.append(ExifInterface.LONGITUDE_EAST);
            sb2.append(aVar.e());
            sb2.append(" : ");
            sb2.append(aVar.k());
            String sb3 = sb2.toString();
            MediaMetadata mediaMetadata = new MediaMetadata(1);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", sb3);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", k);
            mediaMetadata.j1(new WebImage(0, 0, Uri.parse(o3)));
            ArrayList arrayList = new ArrayList();
            MediaInfo.Builder builder = new MediaInfo.Builder(str);
            builder.b(1);
            builder.f33661c = mediaMetadata;
            builder.e = arrayList;
            MediaInfo a10 = builder.a();
            RemoteMediaClient j10 = castSession.j();
            if (j10 == null) {
                vt.a.a("TAG").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                return;
            }
            Context context = e2Var.A;
            s7.a b10 = s7.a.b(context);
            PopupMenu popupMenu = new PopupMenu(context, this.f4039b.f74908b);
            popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new s2(this, a10, 0, j10));
            popupMenu.show();
        }

        public final void d(h5.a aVar, int i2) {
            String valueOf = String.valueOf(aVar.i());
            String valueOf2 = String.valueOf(aVar.i());
            String o3 = aVar.o();
            StringBuilder sb2 = new StringBuilder();
            e2 e2Var = e2.this;
            sb2.append(e2Var.f4023u);
            sb2.append(" : S0");
            sb2.append(e2Var.f4017o);
            sb2.append(ExifInterface.LONGITUDE_EAST);
            sb2.append(aVar.e());
            sb2.append(" : ");
            sb2.append(aVar.k());
            e2Var.f4018p = new Download(valueOf, valueOf2, o3, sb2.toString(), aVar.j());
            String V = e2Var.f4028z.b().V();
            if ("Free".equals(V)) {
                e2.c(e2Var, aVar);
                return;
            }
            boolean equals = "PremuimOnly".equals(V);
            Context context = e2Var.A;
            h7.g gVar = e2Var.E;
            h7.c cVar = e2Var.f4027y;
            int i10 = e2Var.f4024v;
            if (equals) {
                if (i10 == 1 && l0.f(cVar) == 1) {
                    gVar.b();
                    e2.c(e2Var, aVar);
                    return;
                } else if (i10 != 0 || l0.f(cVar) != 1) {
                    t8.d.h(context);
                    return;
                } else {
                    gVar.b();
                    e2.c(e2Var, aVar);
                    return;
                }
            }
            if ("WithAdsUnlock".equals(V)) {
                if (i10 == 1 && l0.f(cVar) == 1) {
                    gVar.b();
                    e2.c(e2Var, aVar);
                } else if (i10 == 0 && l0.f(cVar) == 1) {
                    gVar.b();
                    e2.c(e2Var, aVar);
                } else if (z5.a.a(context)) {
                    e2.c(e2Var, aVar);
                } else {
                    g(aVar, i2, false);
                }
            }
        }

        public final void e(h5.a aVar, int i2, String str) {
            Dialog dialog = new Dialog(e2.this.A);
            WindowManager.LayoutParams g2 = j0.g(b3.d(dialog, 1, R.layout.dialog_bottom_stream, false), 0);
            k0.o(dialog, g2);
            g2.gravity = 80;
            g2.width = -1;
            g2.height = -1;
            LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.vlc);
            LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.mxPlayer);
            LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.easyplexPlayer);
            LinearLayout linearLayout4 = (LinearLayout) dialog.findViewById(R.id.webCast);
            linearLayout.setOnClickListener(new a0(this, str, aVar, dialog, 2));
            linearLayout2.setOnClickListener(new b2(this, str, aVar, dialog, 1));
            linearLayout4.setOnClickListener(new p2(this, str, aVar, dialog, 0));
            int i10 = 0;
            linearLayout3.setOnClickListener(new q2(i2, i10, dialog, this, aVar, str));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
            dialog.findViewById(R.id.bt_close).setOnClickListener(new r2(dialog, i10));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
        }

        public final void f(int i2, h5.a aVar, h5.b bVar, String str) {
            String y3 = bVar.y();
            e2 e2Var = e2.this;
            if (y3 != null && !bVar.y().isEmpty()) {
                e2Var.f4028z.b().Z3(bVar.y());
            }
            if (bVar.G() != null && !bVar.G().isEmpty()) {
                e2Var.f4028z.b().k5(bVar.G());
            }
            String str2 = e2Var.f4020r;
            Integer j10 = i0.j(aVar);
            String k = aVar.k();
            String valueOf = String.valueOf(aVar.i());
            String valueOf2 = String.valueOf(aVar.i());
            String o3 = aVar.o();
            String str3 = "S0" + e2Var.f4017o + ExifInterface.LONGITUDE_EAST + aVar.e() + " : " + aVar.k();
            Context context = e2Var.A;
            Intent intent = new Intent(context, (Class<?>) EasyPlexMainPlayer.class);
            intent.putExtra("easyplex_media_key", k5.a.c(e2Var.n, null, null, "anime", str3, str, o3, null, j10, e2Var.f4017o, valueOf2, str2, k, e2Var.f4022t, Integer.valueOf(i2), valueOf, Integer.valueOf(e2Var.f4024v), bVar.z(), e2Var.f4016m, e2Var.f4025w, aVar.g().intValue(), aVar.n().intValue(), e2Var.G, e2Var.f4023u, Float.parseFloat(aVar.r()), bVar.s(), bVar.r(), bVar.q()));
            intent.putExtra("movie", e2Var.f4019q);
            context.startActivity(intent);
            t8.i.a(aVar, e2Var.f4019q, e2Var.f4027y, e2Var.D, e2Var.G, e2Var.f4017o, str2, e2Var.f4022t, "anime", e2Var.I, e2Var.f4028z);
        }

        public final void g(final h5.a aVar, final int i2, final boolean z2) {
            String valueOf = String.valueOf(aVar.i());
            String valueOf2 = String.valueOf(aVar.i());
            String o3 = aVar.o();
            StringBuilder sb2 = new StringBuilder();
            e2 e2Var = e2.this;
            sb2.append(e2Var.f4023u);
            sb2.append(" : S0");
            sb2.append(e2Var.f4017o);
            sb2.append(ExifInterface.LONGITUDE_EAST);
            sb2.append(aVar.e());
            sb2.append(" : ");
            sb2.append(aVar.k());
            e2Var.f4018p = new Download(valueOf, valueOf2, o3, sb2.toString(), aVar.j());
            final Dialog dialog = new Dialog(e2Var.A);
            WindowManager.LayoutParams g2 = j0.g(b3.d(dialog, 1, R.layout.dialog_subscribe, false), 0);
            k0.o(dialog, g2);
            g2.gravity = 80;
            g2.width = -1;
            g2.height = -1;
            dialog.findViewById(R.id.view_watch_ads_to_play).setOnClickListener(new View.OnClickListener() { // from class: a6.k2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    final e2.e eVar = e2.e.this;
                    e2 e2Var2 = e2.this;
                    String a02 = e2Var2.f4028z.b().a0();
                    Context context = e2Var2.A;
                    boolean equals = context.getString(R.string.wortise).equals(a02);
                    final h5.a aVar2 = aVar;
                    final int i10 = i2;
                    final boolean z3 = z2;
                    if (equals) {
                        e2Var2.f4013i.showAd();
                        e2Var2.f4013i.setListener(new y3(eVar, z3, aVar2, i10));
                    } else {
                        boolean equals2 = context.getString(R.string.applovin).equals(a02);
                        h7.e eVar2 = e2Var2.f4028z;
                        if (equals2) {
                            MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(eVar2.b().F(), (AnimeDetailsActivity) context);
                            e2Var2.f4014j = maxRewardedAd;
                            maxRewardedAd.loadAd();
                            if (e2Var2.f4014j.isReady()) {
                                e2Var2.f4014j.showAd();
                            }
                            e2Var2.f4014j.setListener(new z3(eVar, z3, aVar2, i10));
                        } else if (context.getString(R.string.vungle).equals(a02)) {
                            Vungle.playAd(eVar2.b().f2(), new AdConfig(), new c3(eVar, z3, aVar2, i10));
                        } else if (context.getString(R.string.ironsource).equals(a02)) {
                            LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(eVar2.b().X0());
                            levelPlayRewardedAd.setListener(new d3(eVar, levelPlayRewardedAd, z3, aVar2, i10));
                            levelPlayRewardedAd.loadAd();
                        } else if (context.getString(R.string.unityads).equals(a02)) {
                            UnityAds.load(eVar2.b().Q1(), new h3(eVar, z3, aVar2, i10));
                        } else if (context.getString(R.string.admob).equals(a02)) {
                            RewardedAd rewardedAd = e2Var2.B;
                            if (rewardedAd == null) {
                                Toast.makeText(context, "The rewarded ad wasn't ready yet", 0).show();
                            } else {
                                rewardedAd.setFullScreenContentCallback(new g3(eVar));
                                e2Var2.B.show((AnimeDetailsActivity) context, new OnUserEarnedRewardListener() { // from class: a6.t2
                                    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
                                    public final void onUserEarnedReward(RewardItem rewardItem) {
                                        e2.e eVar3 = e2.e.this;
                                        boolean z10 = z3;
                                        h5.a aVar3 = aVar2;
                                        if (z10) {
                                            eVar3.h(aVar3, i10);
                                        } else {
                                            e2.c(e2.this, aVar3);
                                        }
                                    }
                                });
                            }
                        } else if (context.getString(R.string.appodeal).equals(a02)) {
                            Appodeal.show((AnimeDetailsActivity) context, 128);
                            Appodeal.setRewardedVideoCallbacks(new e3(eVar, z3, aVar2, i10));
                        } else if (context.getString(R.string.facebook).equals(a02)) {
                            InterstitialAd interstitialAd = new InterstitialAd(context, eVar2.b().l());
                            interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new f3(eVar, interstitialAd, z3, aVar2, i10)).build());
                        }
                    }
                    dialog.dismiss();
                }
            });
            dialog.findViewById(R.id.text_view_go_pro).setOnClickListener(new l2(0, this, dialog));
            dialog.findViewById(R.id.bt_close).setOnClickListener(new c1(dialog, 1));
            dialog.show();
            dialog.getWindow().setAttributes(g2);
        }

        @SuppressLint({"StaticFieldLeak"})
        public final void h(h5.a aVar, int i2) {
            e2 e2Var = e2.this;
            if (e2Var.f4028z.b().X1() == 1) {
                String l4 = w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + e2Var.f4019q.K() + "&season=" + e2Var.f4017o + "&episode=" + aVar.e());
                vt.a.f80298a.e(l4, new Object[0]);
                Intent intent = new Intent(e2Var.A, (Class<?>) EmbedActivity.class);
                intent.putExtra("link", l4);
                e2Var.A.startActivity(intent);
                return;
            }
            if (aVar.q().isEmpty()) {
                t8.d.f(e2Var.A);
                return;
            }
            CastSession i10 = a7.h.i(e2Var.A);
            if (e2Var.f4028z.b().A1() == 1) {
                String[] strArr = new String[aVar.q().size()];
                for (int i11 = 0; i11 < aVar.q().size(); i11++) {
                    if (e2Var.f4028z.b().A0() == 1) {
                        strArr[i11] = aVar.q().get(i11).D() + " - " + aVar.q().get(i11).A();
                    } else {
                        strArr[i11] = aVar.q().get(i11).D();
                    }
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(e2Var.A, R.style.MyAlertDialogTheme);
                builder.setTitle(R.string.source_quality);
                builder.setCancelable(true);
                builder.setItems(strArr, new o2(this, aVar, i10, i2, 0));
                builder.show();
                return;
            }
            if (aVar.q().get(0).y() != null && !aVar.q().get(0).y().isEmpty()) {
                t8.c.f78949o = aVar.q().get(0).y();
            }
            if (aVar.q().get(0).G() != null && !aVar.q().get(0).G().isEmpty()) {
                t8.c.f78950p = aVar.q().get(0).G();
            }
            if (aVar.q().get(0).u() == 1) {
                Intent intent2 = new Intent(e2Var.A, (Class<?>) EmbedActivity.class);
                intent2.putExtra("link", aVar.q().get(0).C());
                e2Var.A.startActivity(intent2);
                return;
            }
            if (aVar.q().get(0).F() != 1) {
                if (i10 != null && i10.c()) {
                    c(aVar, i10, aVar.q().get(0).C());
                    return;
                } else if (e2Var.f4028z.b().Y1() == 1) {
                    e(aVar, i2, aVar.q().get(0).C());
                    return;
                } else {
                    f(i2, aVar, aVar.q().get(0), aVar.q().get(0).C());
                    return;
                }
            }
            e2Var.F = new i1.b(e2Var.A);
            if (e2Var.f4028z.b().N0() != null && !m4.b.b(e2Var.f4028z)) {
                i1.b.e = n0.h(e2Var.f4028z, e2Var.F);
            }
            i1.b bVar = e2Var.F;
            String str = t8.c.k;
            bVar.getClass();
            i1.b.f66269d = str;
            i1.b bVar2 = e2Var.F;
            bVar2.f66272b = new b(aVar, i2);
            bVar2.b(aVar.q().get(0).C());
        }
    }

    public e2(String str, String str2, String str3, String str4, SharedPreferences sharedPreferences, h7.c cVar, h7.e eVar, r5.m mVar, String str5, int i2, h7.g gVar, Context context, String str6, Media media, String str7, String str8, h7.d dVar) {
        super(J);
        this.f4015l = false;
        this.f4021s = false;
        this.C = new sm.a();
        this.n = str;
        this.f4017o = str2;
        this.f4020r = str3;
        this.f4026x = sharedPreferences;
        this.f4027y = cVar;
        this.f4028z = eVar;
        this.f4022t = str4;
        this.f4023u = str5;
        this.f4024v = i2;
        this.E = gVar;
        this.D = mVar;
        this.f4025w = str6;
        this.A = context;
        this.f4019q = media;
        this.G = str7;
        this.f4016m = str8;
        this.I = dVar;
    }

    public static void c(e2 e2Var, h5.a aVar) {
        int z12 = e2Var.f4028z.b().z1();
        Context context = e2Var.A;
        if (z12 == 1) {
            if (aVar.a() == null || aVar.a().isEmpty()) {
                t8.d.d(context, context.getString(R.string.about_no_stream_download));
                return;
            } else {
                e2Var.g(aVar, aVar.a());
                return;
            }
        }
        if (aVar.q() == null || aVar.q().isEmpty()) {
            t8.d.d(context, context.getString(R.string.about_no_stream_download));
        } else {
            e2Var.g(aVar, aVar.q());
        }
    }

    public final void d() {
        if (this.B == null) {
            AdRequest build = new AdRequest.Builder().build();
            RewardedAd.load(this.A, this.f4028z.b().r(), build, new c());
        }
    }

    public final void e(h5.a aVar, String str, h5.b bVar) {
        Dialog dialog = new Dialog(this.A);
        WindowManager.LayoutParams g2 = j0.g(b3.d(dialog, 1, R.layout.dialog_download_options, false), 0);
        k0.o(dialog, g2);
        g2.gravity = 80;
        g2.width = -1;
        g2.height = -1;
        LinearLayout linearLayout = (LinearLayout) dialog.findViewById(R.id.withAdm);
        LinearLayout linearLayout2 = (LinearLayout) dialog.findViewById(R.id.withApp);
        LinearLayout linearLayout3 = (LinearLayout) dialog.findViewById(R.id.with1DM);
        linearLayout.setOnClickListener(new a0(this, str, aVar, dialog, 1));
        linearLayout3.setOnClickListener(new b2(this, str, aVar, dialog, 0));
        linearLayout2.setOnClickListener(new c2(this, aVar, str, bVar, dialog));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
        dialog.findViewById(R.id.bt_close).setOnClickListener(new d0(dialog, 2));
        dialog.show();
        dialog.getWindow().setAttributes(g2);
    }

    public final void f(h5.a aVar, String str, h5.b bVar) {
        boolean z2;
        StringBuilder sb2 = new StringBuilder("S0");
        String str2 = this.f4017o;
        sb2.append(str2);
        sb2.append(ExifInterface.LONGITUDE_EAST);
        sb2.append(aVar.e());
        sb2.append(" : ");
        sb2.append(aVar.k());
        String sb3 = sb2.toString();
        Context context = this.A;
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        t6.i iVar = (t6.i) supportFragmentManager.findFragmentByTag("add_download_dialog");
        Media media = this.f4019q;
        if (iVar == null) {
            Intent intent = fragmentActivity.getIntent();
            AddInitParams addInitParams = intent != null ? (AddInitParams) intent.getParcelableExtra("init_params") : null;
            if (addInitParams == null) {
                addInitParams = new AddInitParams();
            }
            StringBuilder q2 = w0.q("S0", str2, ExifInterface.LONGITUDE_EAST);
            q2.append(aVar.e());
            q2.append(" : ");
            q2.append(aVar.k());
            String sb4 = q2.toString();
            StringBuilder q10 = w0.q("S0", str2, ExifInterface.LONGITUDE_EAST);
            q10.append(aVar.e());
            q10.append("_");
            q10.append(aVar.k());
            String sb5 = q10.toString();
            i6.d c2 = g6.d.c(context);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            if (addInitParams.f57707b == null) {
                addInitParams.f57707b = str;
            }
            if (addInitParams.f57711i == null) {
                addInitParams.f57711i = "anime";
            }
            if (addInitParams.f57708c == null) {
                addInitParams.f57708c = sb5.replaceAll("[^a-zA-Z0-9_-]", "");
            }
            if (bVar.G() != null && !bVar.G().isEmpty() && addInitParams.f == null) {
                addInitParams.f = bVar.G();
            }
            if (bVar.y() != null && !bVar.y().isEmpty() && addInitParams.f57710g == null) {
                addInitParams.f57710g = bVar.y();
            }
            if (addInitParams.f57712j == null) {
                addInitParams.f57712j = String.valueOf(aVar.i());
            }
            if (addInitParams.k == null) {
                addInitParams.k = media.getName() + " : " + sb4;
            }
            if (addInitParams.f57713l == null) {
                addInitParams.f57713l = aVar.o();
            }
            if (addInitParams.h == null) {
                addInitParams.h = Uri.parse(c2.e());
            }
            if (addInitParams.n == null) {
                addInitParams.n = Boolean.valueOf(defaultSharedPreferences.getBoolean(context.getString(R.string.add_download_retry_flag), true));
            }
            if (addInitParams.f57715o == null) {
                z2 = false;
                addInitParams.f57715o = Boolean.valueOf(defaultSharedPreferences.getBoolean(context.getString(R.string.add_download_replace_file_flag), false));
            } else {
                z2 = false;
            }
            if (addInitParams.f57714m == null) {
                addInitParams.f57714m = Boolean.valueOf(defaultSharedPreferences.getBoolean(context.getString(R.string.add_download_unmetered_only_flag), z2));
            }
            if (addInitParams.f57716p == null) {
                addInitParams.f57716p = Integer.valueOf(defaultSharedPreferences.getInt(context.getString(R.string.add_download_num_pieces), 1));
            }
            t6.i.n(addInitParams).show(supportFragmentManager, "add_download_dialog");
        }
        Download download = new Download(String.valueOf(aVar.i()), String.valueOf(aVar.i()), aVar.o(), sb3, "");
        this.f4018p = download;
        download.c1(String.valueOf(aVar.i()));
        this.f4018p.o1(this.f4025w);
        this.f4018p.A1(sb3);
        this.f4018p.k1(sb3);
        this.f4018p.F0(aVar.o());
        this.f4018p.f57406x0 = aVar.e();
        Download download2 = this.f4018p;
        String str3 = this.f4020r;
        download2.f57405w0 = str3;
        download2.f57407y0 = 0;
        download2.f57399q0 = "anime";
        String str4 = this.n;
        download2.B1(str4);
        this.f4018p.f57394l0 = String.valueOf(aVar.i());
        this.f4018p.f57408z0 = aVar.k();
        this.f4018p.D0 = String.valueOf(aVar.i());
        Download download3 = this.f4018p;
        download3.C0 = str4;
        download3.B0 = this.f4023u;
        download3.m1(aVar.l());
        Download download4 = this.f4018p;
        download4.A0 = str2;
        download4.f57405w0 = str3;
        download4.f57404v0 = this.f4022t;
        download4.d1(this.f4016m);
        this.f4018p.p1(this.f4024v);
        this.f4018p.b1(aVar.h());
        this.f4018p.Z0(aVar.g());
        this.f4018p.v1(aVar.n());
        Download download5 = this.f4018p;
        download5.f57396n0 = this.G;
        download5.m1(media.S());
        this.C.b(new ym.a(new a2(this, 0)).d(jn.a.f68260b).a());
    }

    @SuppressLint({"StaticFieldLeak"})
    public final void g(h5.a aVar, List<h5.b> list) {
        String[] strArr = new String[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            strArr[i2] = String.valueOf(list.get(i2).D());
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.A, R.style.MyAlertDialogTheme);
        builder.setTitle(R.string.select_quality);
        builder.setCancelable(true);
        builder.setItems(strArr, new z1(this, list, 0, aVar));
        builder.show();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i2) {
        final e eVar = (e) viewHolder;
        final h5.a item = getItem(i2);
        e2 e2Var = e2.this;
        Context context = e2Var.A;
        f7 f7Var = eVar.f4039b;
        t8.u.G(context, item.o(), f7Var.f);
        f7Var.h.setText(item.e() + " - " + item.k());
        f7Var.f74911g.setText(item.l());
        boolean z2 = e2Var.f4021s;
        Context context2 = e2Var.A;
        h7.e eVar2 = e2Var.f4028z;
        if (!z2) {
            String a02 = eVar2.b().a0();
            if (context2.getString(R.string.wortise).equals(a02)) {
                com.wortise.res.rewarded.RewardedAd rewardedAd = new com.wortise.res.rewarded.RewardedAd(context2, eVar2.b().q2());
                e2Var.f4013i = rewardedAd;
                rewardedAd.loadAd();
            } else if (context2.getString(R.string.vungle).equals(a02)) {
                Vungle.loadAd(eVar2.b().f2(), new i3());
            } else if (context2.getString(R.string.applovin).equals(a02)) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(eVar2.b().F(), (AnimeDetailsActivity) context2);
                e2Var.f4014j = maxRewardedAd;
                maxRewardedAd.loadAd();
            } else if (context2.getString(R.string.appodeal).equals(eVar2.b().a0()) && eVar2.b().i() != null) {
                Appodeal.initialize((AnimeDetailsActivity) context2, eVar2.b().i(), 128);
            }
            e2Var.f4021s = true;
            if (e2Var.f4026x.getString(c8.d.a(), c8.d.b()).equals(c8.d.b())) {
                ((AnimeDetailsActivity) context2).finish();
            }
            e2Var.d();
        }
        int w12 = eVar2.b().w1();
        ImageButton imageButton = f7Var.f74912i;
        ImageButton imageButton2 = f7Var.f74909c;
        if (w12 == 1) {
            imageButton.setVisibility(8);
            imageButton2.setVisibility(8);
        }
        if (eVar2.b().w1() == 1) {
            imageButton.setVisibility(8);
            imageButton2.setVisibility(8);
        } else {
            int u12 = eVar2.b().u1();
            r5.m mVar = e2Var.D;
            if (u12 == 1) {
                mVar.f74035i.c(item.i().intValue()).observe((AnimeDetailsActivity) context2, new y2(eVar, item, 0));
            } else {
                mVar.f74036j.p1(String.valueOf(item.i()), eVar2.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new o3(eVar, item));
            }
        }
        f7Var.f74910d.setOnClickListener(new View.OnClickListener() { // from class: a6.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e2.e eVar3 = e2.e.this;
                e2 e2Var2 = e2.this;
                int M0 = e2Var2.f4028z.b().M0();
                Context context3 = e2Var2.A;
                if (M0 == 1 && e2Var2.E.b().a() == null) {
                    Toast.makeText(context3, R.string.you_must_be_logged_in_to_watch_the_stream, 0).show();
                    return;
                }
                h5.a aVar = item;
                if (aVar.d() != 1) {
                    Toast.makeText(context3, context3.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
                } else {
                    eVar3.b(aVar, i2);
                }
            }
        });
        if (eVar2.b().q0() == 0) {
            imageButton2.setImageResource(R.drawable.ic_notavailable);
        }
        imageButton2.setOnClickListener(new v2(i2, eVar, 0, item));
        imageButton.setOnClickListener(new w2(eVar, item, i2, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = f7.f74907l;
        return new e((f7) ViewDataBinding.inflateInternal(from, R.layout.row_seasons2, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.C.d();
        this.f4021s = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow((e) viewHolder);
        this.C.d();
        this.f4021s = false;
    }
}
