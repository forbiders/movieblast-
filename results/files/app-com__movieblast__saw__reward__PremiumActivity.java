package com.movieblast.saw.reward;

import a6.s;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.video.m;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.U3;
import com.movieblast.R;
import com.movieblast.saw.reward.PremiumActivity;
import com.movieblast.saw.reward.a;
import com.smaato.sdk.core.dns.DnsName;
import com.stringcare.library.SC;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.concurrent.ExecutorService;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import m3.w;
import z5.d;
import z5.e;

/* loaded from: classes3.dex */
public class PremiumActivity extends AppCompatActivity {
    public static final /* synthetic */ int n = 0;

    /* renamed from: b, reason: collision with root package name */
    public e f57572b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f57573c;

    /* renamed from: d, reason: collision with root package name */
    public AppCompatButton f57574d;
    public FrameLayout f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressBar f57575g;
    public TextView h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f57576i;

    /* renamed from: j, reason: collision with root package name */
    public String f57577j;
    public int k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f57578l = false;

    /* renamed from: m, reason: collision with root package name */
    public FirebaseAnalytics f57579m;

    public class a implements a.InterfaceC1555a {
        public a() {
        }

        public final void a(String str) {
            PremiumActivity.this.f.postDelayed(new androidx.media3.exoplayer.offline.e(21, this, str), 1500L);
        }
    }

    public final void G() {
        Uri data = getIntent().getData();
        if (data == null) {
            return;
        }
        getIntent().setData(null);
        H(true);
        this.f57578l = true;
        final a aVar = new a();
        ExecutorService executorService = com.movieblast.saw.reward.a.f57581a;
        String queryParameter = data.getQueryParameter("token");
        if (queryParameter == null || !queryParameter.contains(".")) {
            aVar.a("Invalid Token");
            return;
        }
        String[] split = queryParameter.split(DnsName.ESCAPED_DOT, 2);
        if (split.length != 2) {
            aVar.a("Invalid Token");
            return;
        }
        try {
            final long parseLong = Long.parseLong(split[0]);
            final String str = split[1];
            final String string = getSharedPreferences("reward_auth_pref", 0).getString("pending_token", null);
            if (string == null) {
                aVar.a("Token expired");
            } else {
                com.movieblast.saw.reward.a.f57581a.execute(new Runnable() { // from class: z5.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.InterfaceC1555a interfaceC1555a = aVar;
                        String str2 = string;
                        String str3 = str;
                        Context context = this;
                        Handler handler = com.movieblast.saw.reward.a.f57582b;
                        try {
                            long currentTimeMillis = System.currentTimeMillis() / 1000;
                            long j10 = parseLong;
                            if (currentTimeMillis > 300 + j10) {
                                handler.post(new af.d((PremiumActivity.a) interfaceC1555a, 25));
                                return;
                            }
                            String str4 = str2 + DomExceptionUtils.SEPARATOR + j10;
                            String str5 = SC.b(com.movieblast.saw.reward.a.f57583c) + SC.b(com.movieblast.saw.reward.a.f57584d) + SC.b(com.movieblast.saw.reward.a.e);
                            Mac mac = Mac.getInstance("HmacSHA256");
                            Charset charset = StandardCharsets.UTF_8;
                            mac.init(new SecretKeySpec(str5.getBytes(charset), "HmacSHA256"));
                            byte[] doFinal = mac.doFinal(str4.getBytes(charset));
                            String replace = str3.replace('-', '+').replace('_', '/');
                            int length = (4 - (replace.length() % 4)) % 4;
                            if (length > 0) {
                                replace = replace + com.google.android.material.carousel.b.b(length);
                            }
                            if (!MessageDigest.isEqual(doFinal, Base64.decode(replace, 0))) {
                                handler.post(new af.e((PremiumActivity.a) interfaceC1555a, 25));
                                return;
                            }
                            int i2 = context.getSharedPreferences("reward_auth_pref", 0).getInt("pending_reward_hours", 4);
                            context.getSharedPreferences("premium_pref", 0).edit().putLong("premium_expiry", (i2 * 3600000) + System.currentTimeMillis()).putBoolean("had_premium_before", true).apply();
                            context.getSharedPreferences("reward_auth_pref", 0).edit().clear().apply();
                            handler.post(new w((PremiumActivity.a) interfaceC1555a, i2, 1));
                        } catch (Exception e) {
                            handler.post(new m(23, (PremiumActivity.a) interfaceC1555a, e));
                        }
                    }
                });
            }
        } catch (NumberFormatException unused) {
            aVar.a("Invalid Token");
        }
    }

    public final void H(boolean z2) {
        if (!z2) {
            this.f.setVisibility(8);
            this.f57575g.setVisibility(8);
            TextView textView = this.h;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        this.f.setVisibility(0);
        this.f57575g.setVisibility(0);
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setText("Validation in progress...");
            this.h.setVisibility(0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.f57578l) {
            Toast.makeText(this, "Please wait, verifying reward...", 0).show();
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_premium);
        this.f57579m = FirebaseAnalytics.getInstance(this);
        ((ImageView) findViewById(R.id.backbutton)).setOnClickListener(new s(this, 12));
        this.f57573c = (TextView) findViewById(R.id.tvTimer);
        this.f57574d = (AppCompatButton) findViewById(R.id.btnStartTask);
        this.f = (FrameLayout) findViewById(R.id.overlayContainer);
        this.f57575g = (ProgressBar) findViewById(R.id.progressBar);
        this.h = (TextView) findViewById(R.id.tvLoadingText);
        this.f57576i = (TextView) findViewById(R.id.tvStatusLabel);
        SharedPreferences sharedPreferences = getSharedPreferences("reward_prefs", 0);
        if (getIntent().hasExtra(U3.j.D)) {
            sharedPreferences.edit().putString("last_domain", getIntent().getStringExtra(U3.j.D)).putInt("last_reward_hours", getIntent().getIntExtra("reward_hours", 4)).apply();
        }
        this.f57577j = getIntent().getStringExtra(U3.j.D);
        this.k = getIntent().getIntExtra("reward_hours", 4);
        if (this.f57577j == null) {
            SharedPreferences sharedPreferences2 = getSharedPreferences("reward_prefs", 0);
            this.f57577j = sharedPreferences2.getString("last_domain", null);
            this.k = sharedPreferences2.getInt("last_reward_hours", 4);
        }
        e eVar = (e) new ViewModelProvider(this).get(e.class);
        this.f57572b = eVar;
        Handler handler = eVar.f81406c;
        e.a aVar = eVar.e;
        handler.removeCallbacks(aVar);
        eVar.f81407d = new d(this);
        handler.post(aVar);
        this.f57572b.f81405b.observe(this, new b6.d(this, 9));
        this.f57574d.setOnClickListener(new a6.e(this, 14));
        G();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        G();
    }
}
