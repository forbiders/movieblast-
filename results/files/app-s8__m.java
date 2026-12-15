package s8;

import a6.b2;
import a6.b3;
import a6.c2;
import a6.w0;
import a6.z2;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.InputDeviceCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.webkit.ProxyConfig;
import b7.s0;
import c7.d4;
import c7.e2;
import c7.h1;
import c7.j2;
import c7.l1;
import com.amazon.device.ads.DtbConstants;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.appodeal.ads.Appodeal;
import com.balysv.materialripple.MaterialRippleLayout;
import com.facebook.ads.InterstitialAd;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.cast.TextTrackStyle;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.media.RemoteMediaClient;
import com.google.android.gms.common.images.WebImage;
import com.movieblast.R;
import com.movieblast.data.local.entity.History;
import com.movieblast.data.local.entity.Media;
import com.movieblast.ui.base.BaseActivity;
import com.movieblast.ui.home.HomeFragment;
import com.movieblast.ui.player.activities.EasyPlexMainPlayer;
import com.movieblast.ui.player.activities.EmbedActivity;
import com.movieblast.util.NativeUtils;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import com.vungle.warren.AdConfig;
import com.vungle.warren.Vungle;
import com.wortise.res.rewarded.RewardedAd;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import s5.a3;

/* loaded from: classes7.dex */
public final class m extends RecyclerView.Adapter<a> {

    /* renamed from: i, reason: collision with root package name */
    public final b7.a f75730i;

    /* renamed from: j, reason: collision with root package name */
    public MaxRewardedAd f75731j;
    public RewardedAd k;

    /* renamed from: l, reason: collision with root package name */
    public CountDownTimer f75732l;
    public i1.b n;

    /* renamed from: o, reason: collision with root package name */
    public List<History> f75734o;

    /* renamed from: p, reason: collision with root package name */
    public final r5.m f75735p;

    /* renamed from: q, reason: collision with root package name */
    public final r5.a f75736q;

    /* renamed from: r, reason: collision with root package name */
    public final h7.c f75737r;

    /* renamed from: s, reason: collision with root package name */
    public final Context f75738s;

    /* renamed from: t, reason: collision with root package name */
    public final h7.e f75739t;

    /* renamed from: u, reason: collision with root package name */
    public final h7.g f75740u;

    /* renamed from: v, reason: collision with root package name */
    public com.google.android.gms.ads.rewarded.RewardedAd f75741v;

    /* renamed from: y, reason: collision with root package name */
    public final SharedPreferences f75744y;

    /* renamed from: m, reason: collision with root package name */
    public boolean f75733m = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f75742w = false;

    /* renamed from: x, reason: collision with root package name */
    public final sm.a f75743x = new sm.a();

    public m(r5.m mVar, h7.c cVar, h7.e eVar, h7.g gVar, FragmentActivity fragmentActivity, r5.a aVar, b7.a aVar2, SharedPreferences sharedPreferences) {
        this.f75735p = mVar;
        this.f75737r = cVar;
        this.f75739t = eVar;
        this.f75740u = gVar;
        this.f75738s = fragmentActivity;
        this.f75736q = aVar;
        this.f75730i = aVar2;
        this.f75744y = sharedPreferences;
    }

    public static void c(m mVar, c5.b bVar, String str, CastSession castSession, ImageView imageView, History history) {
        mVar.getClass();
        MediaMetadata mediaMetadata = new MediaMetadata(1);
        mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", history.f57415o0);
        mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", history.getName());
        mediaMetadata.j1(new WebImage(0, 0, Uri.parse(bVar.e().get(0).o())));
        ArrayList arrayList = new ArrayList();
        MediaInfo.Builder builder = new MediaInfo.Builder(str);
        builder.b(1);
        builder.f33661c = mediaMetadata;
        builder.e = arrayList;
        MediaInfo a10 = builder.a();
        RemoteMediaClient j10 = castSession.j();
        if (j10 == null) {
            vt.a.a("WatchingHistoryAdapter").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
            return;
        }
        Context context = mVar.f75738s;
        s7.a b10 = s7.a.b(context);
        PopupMenu popupMenu = new PopupMenu(context, imageView);
        popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new e2(mVar, a10, 4, j10));
        popupMenu.show();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<History> list = this.f75734o;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull a aVar, int i2) {
        a aVar2 = aVar;
        m mVar = m.this;
        History history = mVar.f75734o.get(i2);
        boolean z2 = mVar.f75742w;
        Context context = mVar.f75738s;
        h7.e eVar = mVar.f75739t;
        if (!z2) {
            if (eVar.b().a0() != null && "Admob".equals(eVar.b().a0()) && mVar.f75741v == null) {
                com.google.android.gms.ads.rewarded.RewardedAd.load(context, eVar.b().r(), new AdRequest.Builder().build(), new r0(aVar2));
            } else if (context.getString(R.string.applovin).equals(eVar.b().a0())) {
                MaxRewardedAd maxRewardedAd = MaxRewardedAd.getInstance(eVar.b().F(), (BaseActivity) context);
                mVar.f75731j = maxRewardedAd;
                maxRewardedAd.loadAd();
            } else if (context.getString(R.string.wortise).equals(eVar.b().a0())) {
                RewardedAd rewardedAd = new RewardedAd(context, eVar.b().q2());
                mVar.k = rewardedAd;
                rewardedAd.loadAd();
            }
            mVar.f75742w = true;
        }
        a3 a3Var = aVar2.f75746b;
        a3Var.f74710d.setOnClickListener(new a6.k(9, aVar2, history));
        a3Var.f74709c.setOnClickListener(new c7.a(5, aVar2, history));
        d4 d4Var = new d4(aVar2, history, 1);
        MaterialRippleLayout materialRippleLayout = a3Var.f74713j;
        materialRippleLayout.setOnLongClickListener(d4Var);
        materialRippleLayout.setOnClickListener(new h1(5, aVar2, history));
        boolean equals = history.f57420t0.equals("0");
        TextView textView = a3Var.h;
        if (equals) {
            textView.setText(history.p0());
        } else {
            textView.setText(history.f57415o0 + " : " + history.p0());
        }
        int u12 = eVar.b().u1();
        r5.m mVar2 = mVar.f75735p;
        if (u12 == 1) {
            if ("0".equals(history.f57420t0)) {
                mVar2.f74035i.c(Integer.parseInt(history.q0())).observe((BaseActivity) context, new a6.p(aVar2, 5));
            } else if ("1".equals(history.f57420t0) || "anime".equals(history.f57420t0)) {
                mVar2.f74035i.c(Integer.parseInt(history.E0)).observe((BaseActivity) context, new a6.q(aVar2, 5));
            }
        } else if ("0".equals(history.f57420t0)) {
            mVar2.f74036j.p1(history.q0(), eVar.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new o0(aVar2));
        } else if ("1".equals(history.f57420t0)) {
            mVar2.f74036j.p1(history.E0, eVar.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new p0(aVar2));
        } else if ("anime".equals(history.f57420t0)) {
            mVar2.f74036j.p1(history.G0, eVar.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new q0(aVar2));
        }
        ((t8.g) ((t8.h) com.bumptech.glide.c.f(context)).q().U(history.q())).a0().X(f0.j.f64757a).h0(m0.g.c()).e0(R.drawable.placehoder_episodes).N(a3Var.f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        int i10 = a3.f74707l;
        return new a((a3) ViewDataBinding.inflateInternal(from, R.layout.item_history, viewGroup, false, DataBindingUtil.getDefaultComponent()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.f75742w = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(@NonNull a aVar) {
        super.onViewDetachedFromWindow(aVar);
        this.f75742w = false;
    }

    public class a extends RecyclerView.ViewHolder {

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int f75745d = 0;

        /* renamed from: b, reason: collision with root package name */
        public final a3 f75746b;

        public a(@NonNull a3 a3Var) {
            super(a3Var.getRoot());
            this.f75746b = a3Var;
        }

        public static void b(final a aVar, CastSession castSession, final String str, final Media media) {
            aVar.getClass();
            MediaMetadata mediaMetadata = new MediaMetadata(1);
            mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", media.p0());
            mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", media.p0());
            mediaMetadata.j1(new WebImage(0, 0, Uri.parse(media.U())));
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (i2 < media.k0().size()) {
                int i10 = i2 + 1;
                String b10 = media.k0().get(i2).b();
                String a10 = media.k0().get(i2).a();
                MutableLiveData<String> mutableLiveData = t8.u.f78984a;
                TextTrackStyle textTrackStyle = new TextTrackStyle();
                textTrackStyle.f33756d = -16776961;
                textTrackStyle.f33758i = -16711936;
                textTrackStyle.f33755c = SupportMenu.CATEGORY_MASK;
                textTrackStyle.f33757g = InputDeviceCompat.SOURCE_ANY;
                MediaTrack.Builder builder = new MediaTrack.Builder(i10);
                builder.e = a10;
                builder.b(1);
                builder.f33745c = b10;
                builder.f = "en-US";
                arrayList.add(builder.a());
                i2 = i10;
            }
            MediaInfo.Builder builder2 = new MediaInfo.Builder(str);
            builder2.b(1);
            builder2.f33661c = mediaMetadata;
            builder2.e = arrayList;
            final MediaInfo a11 = builder2.a();
            final RemoteMediaClient j10 = castSession.j();
            if (j10 == null) {
                vt.a.a("WatchingHistoryAdapter").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                return;
            }
            m mVar = m.this;
            s7.a b11 = s7.a.b(mVar.f75738s);
            PopupMenu popupMenu = new PopupMenu(mVar.f75738s, aVar.f75746b.f);
            popupMenu.getMenuInflater().inflate((b11.h || b11.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: s8.a
                /* JADX WARN: Removed duplicated region for block: B:15:0x00a8  */
                /* JADX WARN: Removed duplicated region for block: B:18:0x00bb  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x00c8  */
                @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onMenuItemClick(android.view.MenuItem r14) {
                    /*
                        r13 = this;
                        r0 = 0
                        r1 = 1
                        s8.m$a r2 = s8.m.a.this
                        s8.m r2 = s8.m.this
                        android.content.Context r3 = r2.f75738s
                        s7.a r3 = s7.a.b(r3)
                        com.google.android.gms.cast.MediaQueueItem$Builder r4 = new com.google.android.gms.cast.MediaQueueItem$Builder
                        com.google.android.gms.cast.MediaInfo r5 = r2
                        r4.<init>(r5)
                        r4.b()
                        r4.c()
                        com.google.android.gms.cast.MediaQueueItem r4 = r4.a()
                        com.google.android.gms.cast.MediaQueueItem[] r5 = new com.google.android.gms.cast.MediaQueueItem[r1]
                        r5[r0] = r4
                        boolean r6 = r3.h
                        java.util.concurrent.CopyOnWriteArrayList r7 = r3.f75661b
                        com.google.android.gms.cast.framework.media.RemoteMediaClient r8 = r3
                        android.content.Context r2 = r2.f75738s
                        r9 = 2131361868(0x7f0a004c, float:1.83435E38)
                        r10 = 2131361887(0x7f0a005f, float:1.834354E38)
                        if (r6 == 0) goto L4f
                        int r6 = r7.size()
                        if (r6 <= 0) goto L4f
                        int r3 = r14.getItemId()
                        if (r3 == r10) goto L43
                        int r3 = r14.getItemId()
                        if (r3 != r9) goto Ld0
                    L43:
                        com.google.android.gms.cast.MediaQueueItem[] r3 = u7.b.a(r7, r4)
                        int r4 = r7.size()
                        r8.v(r3, r4)
                        goto L66
                    L4f:
                        int r6 = r7.size()
                        if (r6 != 0) goto L59
                        r8.v(r5, r0)
                        goto L66
                    L59:
                        com.google.android.gms.cast.MediaQueueItem r6 = r3.e
                        int r6 = r6.f33700c
                        int r11 = r14.getItemId()
                        if (r11 != r10) goto L68
                        r8.s(r4, r6)
                    L66:
                        r3 = 0
                        goto La2
                    L68:
                        int r11 = r14.getItemId()
                        r12 = 2131361886(0x7f0a005e, float:1.8343537E38)
                        if (r11 != r12) goto L92
                        int r6 = r3.d(r6)
                        int r7 = r7.size()
                        int r7 = r7 - r1
                        if (r6 != r7) goto L80
                        r8.r(r4)
                        goto L8a
                    L80:
                        int r6 = r6 + r1
                        com.google.android.gms.cast.MediaQueueItem r3 = r3.c(r6)
                        int r3 = r3.f33700c
                        r8.t(r5, r3)
                    L8a:
                        r3 = 2131955330(0x7f130e82, float:1.9547184E38)
                        java.lang.String r3 = r2.getString(r3)
                        goto La2
                    L92:
                        int r3 = r14.getItemId()
                        if (r3 != r9) goto Ld0
                        r8.r(r4)
                        r3 = 2131955331(0x7f130e83, float:1.9547186E38)
                        java.lang.String r3 = r2.getString(r3)
                    La2:
                        int r4 = r14.getItemId()
                        if (r4 != r10) goto Lb2
                        android.content.Intent r4 = new android.content.Intent
                        java.lang.Class<com.movieblast.ui.player.cast.ExpandedControlsActivity> r5 = com.movieblast.ui.player.cast.ExpandedControlsActivity.class
                        r4.<init>(r2, r5)
                        r2.startActivity(r4)
                    Lb2:
                        int r14 = r14.getItemId()
                        r4 = 2131361888(0x7f0a0060, float:1.8343541E38)
                        if (r14 != r4) goto Lc2
                        java.lang.String r14 = r4
                        com.movieblast.data.local.entity.Media r4 = r5
                        t8.u.c0(r2, r14, r4)
                    Lc2:
                        boolean r14 = android.text.TextUtils.isEmpty(r3)
                        if (r14 != 0) goto Lcf
                        android.widget.Toast r14 = android.widget.Toast.makeText(r2, r3, r0)
                        r14.show()
                    Lcf:
                        r0 = r1
                    Ld0:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: s8.a.onMenuItemClick(android.view.MenuItem):boolean");
                }
            });
            popupMenu.show();
        }

        public static void c(a aVar, c5.b bVar, History history, int i2, String str) {
            aVar.getClass();
            String p02 = history.p0();
            Integer j10 = a6.i0.j(bVar.e().get(0));
            String k = bVar.e().get(0).k();
            String valueOf = String.valueOf(bVar.e().get(0).i());
            String str2 = history.D0;
            String str3 = history.f57423w0;
            String valueOf2 = String.valueOf(bVar.e().get(0).i());
            String o3 = bVar.e().get(0).o();
            String D = bVar.e().get(0).q().get(i2).D();
            int parseInt = Integer.parseInt(bVar.e().get(0).s());
            float parseFloat = Float.parseFloat(bVar.e().get(0).r());
            m mVar = m.this;
            Intent intent = new Intent(mVar.f75738s, (Class<?>) EasyPlexMainPlayer.class);
            intent.putExtra("easyplex_media_key", k5.a.c(history.F0, null, D, "anime", p02, str, o3, null, j10, str2, valueOf2, String.valueOf(parseInt), k, str3, Integer.valueOf(history.B0), valueOf, Integer.valueOf(history.V()), bVar.e().get(0).q().get(i2).z(), history.K(), history.U(), bVar.e().get(0).g().intValue(), bVar.e().get(0).n().intValue(), history.f57425y0, history.f57415o0, parseFloat, bVar.e().get(0).q().get(i2).s(), bVar.e().get(0).q().get(i2).r(), bVar.e().get(0).q().get(i2).q()));
            intent.putExtra("history", history);
            mVar.f75738s.startActivity(intent);
        }

        public static void d(a aVar, Media media, int i2, History history, String str) {
            aVar.getClass();
            m mVar = m.this;
            Intent intent = new Intent(mVar.f75738s, (Class<?>) EasyPlexMainPlayer.class);
            intent.putExtra("easyplex_media_key", k5.a.c(history.q0(), null, media.y0().get(i2).l(), "0", media.p0(), str, media.q(), null, null, null, null, null, null, null, null, null, Integer.valueOf(media.V()), media.y0().get(i2).g(), media.K(), media.U(), media.H().intValue(), media.i0().intValue(), history.f57425y0, history.f57415o0, media.C0(), media.y0().get(i2).c(), media.y0().get(i2).b(), media.y0().get(i2).a()));
            mVar.f75738s.startActivity(intent);
        }

        public static void e(a aVar, c5.b bVar, History history, int i2, String str) {
            aVar.getClass();
            String p02 = history.p0();
            Integer j10 = a6.i0.j(bVar.e().get(0));
            String k = bVar.e().get(0).k();
            String valueOf = String.valueOf(bVar.e().get(0).i());
            String str2 = history.D0;
            String str3 = history.f57423w0;
            String valueOf2 = String.valueOf(bVar.e().get(0).i());
            String o3 = bVar.e().get(0).o();
            String D = bVar.e().get(0).q().get(i2).D();
            int parseInt = Integer.parseInt(bVar.e().get(0).m());
            float parseFloat = Float.parseFloat(bVar.e().get(0).r());
            m mVar = m.this;
            Intent intent = new Intent(mVar.f75738s, (Class<?>) EasyPlexMainPlayer.class);
            intent.putExtra("easyplex_media_key", k5.a.c(history.F0, null, D, "1", p02, str, o3, null, j10, str2, valueOf2, String.valueOf(parseInt), k, str3, Integer.valueOf(history.B0), valueOf, Integer.valueOf(history.V()), bVar.e().get(0).q().get(i2).z(), history.K(), history.U(), bVar.e().get(0).g().intValue(), bVar.e().get(0).n().intValue(), history.f57425y0, history.f57415o0, parseFloat, bVar.e().get(0).q().get(i2).s(), bVar.e().get(0).q().get(i2).r(), bVar.e().get(0).q().get(i2).q()));
            intent.putExtra("history", history);
            mVar.f75738s.startActivity(intent);
        }

        public static void f(a aVar) {
            m mVar = m.this;
            Context context = mVar.f75738s;
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            t8.d.c(mVar.f75738s, "If you are using any Ad-blockers like Adguard DNS or DNS ad-blockers etc, Please Disable Ad-blocker and Restart app then Try again.");
        }

        public final void g(History history) {
            boolean equals = history.f57420t0.equals("0");
            m mVar = m.this;
            if (equals) {
                r5.m mVar2 = mVar.f75735p;
                mVar2.f74036j.M0(history.getId(), mVar.f75739t.b().f70498a).f(jn.a.f68260b).d(qm.b.a()).b(new b(history));
                return;
            }
            if (history.f57420t0.equals("1")) {
                r5.m mVar3 = mVar.f75735p;
                a6.m0.f(mVar3.f74036j.M(history.E0, mVar.f75739t.b().f70498a).f(jn.a.f68260b)).b(new c(history));
                return;
            }
            r5.m mVar4 = mVar.f75735p;
            a6.m0.f(mVar4.f74036j.L(history.G0, mVar.f75739t.b().f70498a).f(jn.a.f68260b)).b(new d(history));
        }

        public final void h(History history) {
            b7.a aVar;
            b7.a aVar2;
            m mVar = m.this;
            if (mVar.f75739t.b().z0() == 1 && (aVar2 = mVar.f75730i) != null) {
                HomeFragment homeFragment = (HomeFragment) aVar2;
                homeFragment.f57853x.removeCallbacks(homeFragment.f57856y0);
            }
            h7.e eVar = mVar.f75739t;
            String a02 = eVar.b().a0();
            Context context = mVar.f75738s;
            if (context.getString(R.string.applovin).equals(a02)) {
                if (mVar.f75731j.isReady()) {
                    mVar.f75731j.showAd();
                }
                mVar.f75731j.setListener(new s8.c(this, history));
            } else if (context.getString(R.string.vungle).equals(a02)) {
                Vungle.loadAd(eVar.b().f2(), new f());
                Vungle.playAd(eVar.b().f2(), new AdConfig(), new g(this, history));
            } else if (context.getString(R.string.ironsource).equals(a02)) {
                if (a6.i0.s(eVar, "1") || a6.i0.s(eVar, "2")) {
                    LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(eVar.b().V0());
                    levelPlayInterstitialAd.setListener(new e(this, levelPlayInterstitialAd, history));
                    levelPlayInterstitialAd.loadAd();
                    if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                        Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    } else {
                        x5.b.c(context);
                        g(history);
                    }
                } else {
                    LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(eVar.b().X0());
                    levelPlayRewardedAd.setListener(new s8.d(this, levelPlayRewardedAd, history));
                    levelPlayRewardedAd.loadAd();
                    if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                        Toast.makeText(context, "Loading ad, please wait...", 1).show();
                    } else {
                        x5.b.c(context);
                        g(history);
                    }
                }
            } else if (context.getString(R.string.unityads).equals(a02)) {
                if (a6.i0.s(eVar, "1") || a6.i0.s(eVar, "2")) {
                    i(eVar.b().P1(), history);
                } else {
                    i(eVar.b().Q1(), history);
                }
            } else if (context.getString(R.string.admob).equals(a02)) {
                com.google.android.gms.ads.rewarded.RewardedAd rewardedAd = mVar.f75741v;
                if (rewardedAd == null) {
                    Toast.makeText(context, "The rewarded ad wasn't ready yet", 0).show();
                } else {
                    rewardedAd.setFullScreenContentCallback(new j(this));
                    mVar.f75741v.show((BaseActivity) context, new a3.a(12, this, history));
                }
            } else if (context.getString(R.string.facebook).equals(a02)) {
                InterstitialAd interstitialAd = new InterstitialAd(context, eVar.b().l());
                interstitialAd.loadAd(interstitialAd.buildLoadAdConfig().withAdListener(new h(this, interstitialAd, history)).build());
            } else if (context.getString(R.string.appodeal).equals(a02)) {
                Appodeal.show((BaseActivity) context, 128);
                Appodeal.setRewardedVideoCallbacks(new i(this, history));
                if (eVar.b().f1() == null || android.support.v4.media.session.i.s(eVar, "adblocker")) {
                    Toast.makeText(context, "Loading ad, please wait...", 1).show();
                } else {
                    x5.b.c(context);
                    g(history);
                }
            } else if (context.getString(R.string.wortise).equals(a02)) {
                mVar.k.showAd();
                mVar.k.setListener(new s8.b(this, history));
            }
            if (eVar.b().z0() != 1 || (aVar = mVar.f75730i) == null) {
                return;
            }
            HomeFragment homeFragment2 = (HomeFragment) aVar;
            homeFragment2.f57853x.postDelayed(homeFragment2.f57856y0, homeFragment2.f57829k0.b().B1() * 1000);
        }

        public final void i(String str, History history) {
            UnityAds.load(str, new C1901a(str, history));
            m mVar = m.this;
            if (mVar.f75739t.b().f1() == null || android.support.v4.media.session.i.s(mVar.f75739t, "adblocker")) {
                Toast.makeText(mVar.f75738s, "Loading ad, please wait...", 1).show();
            } else {
                x5.b.c(mVar.f75738s);
                g(history);
            }
        }

        public class b implements rm.h<Media> {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ History f75752b;

            public b(History history) {
                this.f75752b = history;
            }

            @Override // rm.h
            @SuppressLint({"StaticFieldLeak"})
            public final void onNext(@NotNull Media media) {
                Media media2 = media;
                int C = media2.C();
                a aVar = a.this;
                if (C != 1) {
                    Context context = m.this.f75738s;
                    Toast.makeText(context, context.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
                    return;
                }
                int X1 = m.this.f75739t.b().X1();
                m mVar = m.this;
                if (X1 == 1) {
                    String str = "https://vidsrc.xyz/embed/movie/" + media2.K();
                    Intent intent = new Intent(mVar.f75738s, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", str);
                    mVar.f75738s.startActivity(intent);
                    return;
                }
                if (media2.y0().isEmpty()) {
                    t8.d.e(mVar.f75738s);
                    return;
                }
                CastSession i2 = a7.h.i(mVar.f75738s);
                int A1 = mVar.f75739t.b().A1();
                History history = this.f75752b;
                if (A1 == 1) {
                    String[] strArr = new String[media2.y0().size()];
                    for (int i10 = 0; i10 < media2.y0().size(); i10++) {
                        if (mVar.f75739t.b().A0() == 1) {
                            strArr[i10] = media2.y0().get(i10).l() + " - " + media2.y0().get(i10).h();
                        } else {
                            strArr[i10] = media2.y0().get(i10).l();
                        }
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(mVar.f75738s, R.style.MyAlertDialogTheme);
                    builder.setTitle(R.string.select_quality);
                    builder.setCancelable(true);
                    builder.setItems(strArr, new o8.b(this, media2, i2, history));
                    builder.show();
                    return;
                }
                if (media2.y0().get(0).f() != null && !media2.y0().get(0).f().isEmpty()) {
                    t8.c.f78949o = media2.y0().get(0).f();
                }
                if (media2.y0().get(0).n() != null && !media2.y0().get(0).n().isEmpty()) {
                    t8.c.f78950p = media2.y0().get(0).n();
                }
                if (media2.y0().get(0).d() == 1) {
                    Intent intent2 = new Intent(mVar.f75738s, (Class<?>) EmbedActivity.class);
                    intent2.putExtra("link", media2.y0().get(0).i());
                    mVar.f75738s.startActivity(intent2);
                    return;
                }
                if (media2.y0().get(0).m() == 1) {
                    mVar.n = new i1.b(mVar.f75738s);
                    if (mVar.f75739t.b().N0() != null && !m4.b.b(mVar.f75739t)) {
                        i1.b.e = a6.n0.h(mVar.f75739t, mVar.n);
                    }
                    i1.b bVar = mVar.n;
                    String str2 = t8.c.k;
                    bVar.getClass();
                    i1.b.f66269d = str2;
                    i1.b bVar2 = mVar.n;
                    bVar2.f66272b = new w(this, i2, media2);
                    bVar2.b(media2.y0().get(0).i());
                    return;
                }
                if (mVar.f75739t.b().Y1() != 1) {
                    String i11 = media2.y0().get(0).i();
                    if (!i11.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat = DtbConstants.HTTPS.concat(i11);
                        i11 = (mVar.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(mVar.f75739t, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                    }
                    if (mVar.f75739t.b().f1() != null && android.support.v4.media.session.i.s(mVar.f75739t, "linkcheck")) {
                        a7.i.p(i11);
                    }
                    a.d(aVar, media2, 0, history, i11);
                    return;
                }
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
                String i12 = media2.y0().get(0).i();
                if (!i12.startsWith(ProxyConfig.MATCH_HTTP)) {
                    String concat2 = DtbConstants.HTTPS.concat(i12);
                    i12 = (mVar.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(mVar.f75739t, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                }
                String str3 = i12;
                if (mVar.f75739t.b().f1() != null && android.support.v4.media.session.i.s(mVar.f75739t, "linkcheck")) {
                    a7.i.p(str3);
                }
                linearLayout.setOnClickListener(new a6.x((Object) this, str3, (Object) media2, dialog, 5));
                int i13 = 6;
                linearLayout2.setOnClickListener(new z2((Object) this, str3, (Object) media2, dialog, i13));
                linearLayout4.setOnClickListener(new s0(this, str3, media2, dialog, i13));
                linearLayout3.setOnClickListener(new n(this, media2, this.f75752b, str3, dialog, 0));
                dialog.show();
                dialog.getWindow().setAttributes(g2);
                dialog.findViewById(R.id.bt_close).setOnClickListener(new a6.l(dialog, 4));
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

        public class c implements rm.h<c5.b> {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ History f75754b;

            public c(History history) {
                this.f75754b = history;
            }

            @Override // rm.h
            public final void onNext(@NotNull c5.b bVar) {
                c5.b bVar2 = bVar;
                a aVar = a.this;
                if (m.this.f75739t.b().w1() == 1) {
                    return;
                }
                m mVar = m.this;
                int M0 = mVar.f75739t.b().M0();
                Context context = mVar.f75738s;
                if (M0 == 1 && mVar.f75740u.b().a() == null) {
                    Toast.makeText(context, R.string.you_must_be_logged_in_to_download_the_stream, 0).show();
                    return;
                }
                List<h5.a> e = bVar2.e();
                if (e == null || e.isEmpty()) {
                    Toast.makeText(context, context.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
                    return;
                }
                if (e.get(0).d() != 1) {
                    Toast.makeText(context, context.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
                    return;
                }
                h7.e eVar = mVar.f75739t;
                int X1 = eVar.b().X1();
                History history = this.f75754b;
                if (X1 == 1) {
                    String l4 = w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + history.K() + "&season=" + history.f57423w0 + "&episode=" + bVar2.e().get(0).e());
                    vt.a.f80298a.e(l4, new Object[0]);
                    Intent intent = new Intent(context, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", l4);
                    context.startActivity(intent);
                    return;
                }
                if (bVar2.e().get(0).q() == null || bVar2.e().get(0).q().isEmpty()) {
                    t8.d.e(context);
                    return;
                }
                if (eVar.b().A1() == 1) {
                    String[] strArr = new String[bVar2.e().get(0).q().size()];
                    for (int i2 = 0; i2 < bVar2.e().get(0).q().size(); i2++) {
                        if (eVar.b().A0() == 1) {
                            strArr[i2] = bVar2.e().get(0).q().get(i2).D() + " - " + bVar2.e().get(0).q().get(i2).A();
                        } else {
                            strArr[i2] = bVar2.e().get(0).q().get(i2).D();
                        }
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.MyAlertDialogTheme);
                    builder.setTitle(R.string.source_quality);
                    builder.setCancelable(true);
                    builder.setItems(strArr, new l1(this, bVar2, 1, history));
                    builder.show();
                    return;
                }
                if (bVar2.e().get(0).q().get(0).y() != null && !bVar2.e().get(0).q().get(0).y().isEmpty()) {
                    t8.c.f78949o = bVar2.e().get(0).q().get(0).y();
                }
                if (bVar2.e().get(0).q().get(0).G() != null && !bVar2.e().get(0).q().get(0).G().isEmpty()) {
                    t8.c.f78950p = bVar2.e().get(0).q().get(0).G();
                }
                CastSession i10 = a7.h.i(context);
                if (i10 != null && i10.c()) {
                    MediaMetadata mediaMetadata = new MediaMetadata(1);
                    mediaMetadata.m1("com.google.android.gms.cast.metadata.TITLE", bVar2.e().get(0).k());
                    mediaMetadata.m1("com.google.android.gms.cast.metadata.SUBTITLE", bVar2.e().get(0).k());
                    mediaMetadata.j1(new WebImage(0, 0, Uri.parse(bVar2.e().get(0).o())));
                    ArrayList arrayList = new ArrayList();
                    MediaInfo.Builder builder2 = new MediaInfo.Builder(bVar2.e().get(0).q().get(0).C());
                    builder2.b(1);
                    builder2.f33661c = mediaMetadata;
                    builder2.e = arrayList;
                    MediaInfo a10 = builder2.a();
                    RemoteMediaClient j10 = i10.j();
                    if (j10 == null) {
                        vt.a.a("WatchingHistoryAdapter").h("showQueuePopup(): null RemoteMediaClient", new Object[0]);
                        return;
                    }
                    s7.a b10 = s7.a.b(context);
                    PopupMenu popupMenu = new PopupMenu(context, aVar.f75746b.f);
                    popupMenu.getMenuInflater().inflate((b10.h || b10.f75661b.size() == 0) ? R.menu.detached_popup_add_to_queue : R.menu.popup_add_to_queue, popupMenu.getMenu());
                    popupMenu.setOnMenuItemClickListener(new e2(this, a10, 5, j10));
                    popupMenu.show();
                    return;
                }
                if (bVar2.e().get(0).q().get(0).u() == 1) {
                    String C = bVar2.e().get(0).q().get(0).C();
                    Intent intent2 = new Intent(mVar.f75738s, (Class<?>) EmbedActivity.class);
                    intent2.putExtra("link", C);
                    mVar.f75738s.startActivity(intent2);
                    return;
                }
                if (bVar2.e().get(0).q().get(0).F() == 1) {
                    mVar.n = new i1.b(context);
                    if (eVar.b().N0() != null && !m4.b.b(eVar)) {
                        i1.b.e = a6.n0.h(eVar, mVar.n);
                    }
                    i1.b bVar3 = mVar.n;
                    String str = t8.c.k;
                    bVar3.getClass();
                    i1.b.f66269d = str;
                    i1.b bVar4 = mVar.n;
                    bVar4.f66272b = new d0(this, bVar2);
                    bVar4.b(bVar2.e().get(0).q().get(0).C());
                    return;
                }
                if (eVar.b().Y1() != 1) {
                    String C2 = bVar2.e().get(0).q().get(0).C();
                    if (!C2.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat = DtbConstants.HTTPS.concat(C2);
                        C2 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                    }
                    if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                        a7.i.p(C2);
                    }
                    a.e(aVar, bVar2, history, 0, C2);
                    return;
                }
                Dialog f = a6.a3.f(context, 1, R.layout.dialog_bottom_stream, false);
                WindowManager.LayoutParams g2 = a6.j0.g(f.getWindow(), 0);
                a6.k0.o(f, g2);
                g2.gravity = 80;
                g2.width = -1;
                g2.height = -1;
                LinearLayout linearLayout = (LinearLayout) f.findViewById(R.id.vlc);
                LinearLayout linearLayout2 = (LinearLayout) f.findViewById(R.id.mxPlayer);
                LinearLayout linearLayout3 = (LinearLayout) f.findViewById(R.id.easyplexPlayer);
                LinearLayout linearLayout4 = (LinearLayout) f.findViewById(R.id.webCast);
                String C3 = bVar2.e().get(0).q().get(0).C();
                if (!C3.startsWith(ProxyConfig.MATCH_HTTP)) {
                    String concat2 = DtbConstants.HTTPS.concat(C3);
                    C3 = (eVar.b().f1() == null || !android.support.v4.media.session.i.s(eVar, "hmac")) ? NativeUtils.checkSecureEnvi(concat2) : x5.d.a(concat2);
                }
                String str2 = C3;
                if (eVar.b().f1() != null && android.support.v4.media.session.i.s(eVar, "linkcheck")) {
                    a7.i.p(str2);
                }
                linearLayout.setOnClickListener(new j2(this, str2, bVar2, f, 6));
                linearLayout2.setOnClickListener(new a6.a0(this, str2, bVar2, f, 8));
                linearLayout4.setOnClickListener(new b2(this, str2, bVar2, f, 7));
                linearLayout3.setOnClickListener(new c2(this, bVar2, this.f75754b, str2, f));
                f.show();
                f.getWindow().setAttributes(g2);
                f.findViewById(R.id.bt_close).setOnClickListener(new a6.d0(f, 11));
                f.show();
                f.getWindow().setAttributes(g2);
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

        public class d implements rm.h<c5.b> {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ History f75756b;

            public d(History history) {
                this.f75756b = history;
            }

            @Override // rm.h
            @SuppressLint({"StaticFieldLeak"})
            public final void onNext(@NotNull c5.b bVar) {
                c5.b bVar2 = bVar;
                a aVar = a.this;
                if (m.this.f75739t.b().w1() == 1) {
                    return;
                }
                m mVar = m.this;
                if (mVar.f75739t.b().M0() == 1 && mVar.f75740u.b().a() == null) {
                    Toast.makeText(mVar.f75738s, R.string.you_must_be_logged_in_to_download_the_stream, 0).show();
                    return;
                }
                if (bVar2.e().get(0).d() != 1) {
                    Context context = mVar.f75738s;
                    Toast.makeText(context, context.getString(R.string.stream_is_currently_not_available_for_this_media), 0).show();
                    return;
                }
                int X1 = mVar.f75739t.b().X1();
                History history = this.f75756b;
                if (X1 == 1) {
                    String l4 = w0.l("https://vidsrc.xyz/embed/", "tv?imdb=" + history.K() + "&season=" + history.f57423w0 + "&episode=" + bVar2.e().get(0).e());
                    vt.a.f80298a.e(l4, new Object[0]);
                    Intent intent = new Intent(mVar.f75738s, (Class<?>) EmbedActivity.class);
                    intent.putExtra("link", l4);
                    mVar.f75738s.startActivity(intent);
                    return;
                }
                if (mVar.f75739t.b().A1() == 1) {
                    String[] strArr = new String[bVar2.e().get(0).q().size()];
                    for (int i2 = 0; i2 < bVar2.e().get(0).q().size(); i2++) {
                        if (mVar.f75739t.b().A0() == 1) {
                            strArr[i2] = bVar2.e().get(0).q().get(i2).D() + " - " + bVar2.e().get(0).q().get(i2).A();
                        } else {
                            strArr[i2] = bVar2.e().get(0).q().get(i2).D();
                        }
                    }
                    AlertDialog.Builder builder = new AlertDialog.Builder(mVar.f75738s, R.style.MyAlertDialogTheme);
                    builder.setTitle(R.string.source_quality);
                    builder.setCancelable(true);
                    builder.setItems(strArr, new l8.a(this, bVar2, 1, history));
                    builder.show();
                    return;
                }
                if (bVar2.e().get(0).q().get(0).y() != null && !bVar2.e().get(0).q().get(0).y().isEmpty()) {
                    t8.c.f78949o = bVar2.e().get(0).q().get(0).y();
                }
                if (bVar2.e().get(0).q().get(0).G() != null && !bVar2.e().get(0).q().get(0).G().isEmpty()) {
                    t8.c.f78950p = bVar2.e().get(0).q().get(0).G();
                }
                if (bVar2.e().get(0).q().get(0).u() == 1) {
                    Intent intent2 = new Intent(mVar.f75738s, (Class<?>) EmbedActivity.class);
                    intent2.putExtra("link", bVar2.e().get(0).q().get(0).C());
                    mVar.f75738s.startActivity(intent2);
                    return;
                }
                if (bVar2.e().get(0).q().get(0).F() != 1) {
                    String C = bVar2.e().get(0).q().get(0).C();
                    if (!C.startsWith(ProxyConfig.MATCH_HTTP)) {
                        String concat = DtbConstants.HTTPS.concat(C);
                        C = (mVar.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(mVar.f75739t, "hmac")) ? NativeUtils.checkSecureEnvi(concat) : x5.d.a(concat);
                    }
                    if (mVar.f75739t.b().f1() != null && android.support.v4.media.session.i.s(mVar.f75739t, "linkcheck")) {
                        a7.i.p(C);
                    }
                    a.c(aVar, bVar2, history, 0, C);
                    return;
                }
                mVar.n = new i1.b(mVar.f75738s);
                if (mVar.f75739t.b().N0() != null && !m4.b.b(mVar.f75739t)) {
                    i1.b.e = a6.n0.h(mVar.f75739t, mVar.n);
                }
                i1.b bVar3 = mVar.n;
                String str = t8.c.k;
                bVar3.getClass();
                i1.b.f66269d = str;
                i1.b bVar4 = mVar.n;
                bVar4.f66272b = new j0(this, bVar2);
                bVar4.b(bVar2.e().get(0).q().get(0).C());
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

        /* renamed from: s8.m$a$a, reason: collision with other inner class name */
        public class C1901a implements IUnityAdsLoadListener {

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f75748b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ History f75749c;

            public C1901a(String str, History history) {
                this.f75748b = str;
                this.f75749c = history;
            }

            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public final void onUnityAdsAdLoaded(String str) {
                UnityAds.show((BaseActivity) m.this.f75738s, this.f75748b, new C1902a());
            }

            @Override // com.unity3d.ads.IUnityAdsLoadListener
            public final void onUnityAdsFailedToLoad(String str, UnityAds.UnityAdsLoadError unityAdsLoadError, String str2) {
                a6.j0.p("Ad load failed: ", str2, "WatchingHistoryAdapter");
                a aVar = a.this;
                if (m.this.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(m.this.f75739t, "adblocker")) {
                    return;
                }
                a.f(aVar);
            }

            /* renamed from: s8.m$a$a$a, reason: collision with other inner class name */
            public class C1902a implements IUnityAdsShowListener {
                public C1902a() {
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowComplete(String str, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
                    C1901a c1901a = C1901a.this;
                    if (m.this.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(m.this.f75739t, "adblocker")) {
                        return;
                    }
                    x5.b.c(m.this.f75738s);
                    a.this.g(c1901a.f75749c);
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowFailure(String str, UnityAds.UnityAdsShowError unityAdsShowError, String str2) {
                    a6.j0.p("Ad show failed: ", str2, "WatchingHistoryAdapter");
                    C1901a c1901a = C1901a.this;
                    if (m.this.f75739t.b().f1() == null || !android.support.v4.media.session.i.s(m.this.f75739t, "adblocker")) {
                        return;
                    }
                    a.f(a.this);
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowClick(String str) {
                }

                @Override // com.unity3d.ads.IUnityAdsShowListener
                public final void onUnityAdsShowStart(String str) {
                }
            }
        }
    }
}
