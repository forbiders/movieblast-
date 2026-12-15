package x5;

import a6.w0;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.U3;
import com.movieblast.EasyPlexApp;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.dnsoverhttps.DnsOverHttps;
import org.json.JSONObject;
import t8.u;

/* loaded from: classes3.dex */
public final class c implements Dns {

    /* renamed from: d, reason: collision with root package name */
    public static volatile c f80616d;

    /* renamed from: a, reason: collision with root package name */
    public final Dns f80617a;

    /* renamed from: b, reason: collision with root package name */
    public final Dns f80618b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap<String, a> f80619c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final List<InetAddress> f80620a;

        /* renamed from: b, reason: collision with root package name */
        public final long f80621b = System.currentTimeMillis();

        public a(List<InetAddress> list) {
            this.f80620a = Collections.unmodifiableList(new ArrayList(list));
        }
    }

    public c() {
        Dns dns = Dns.SYSTEM;
        this.f80617a = dns;
        this.f80618b = dns;
        this.f80619c = new ConcurrentHashMap<>();
        try {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.d(dns);
            OkHttpClient okHttpClient = new OkHttpClient(builder);
            DnsOverHttps.Builder client = new DnsOverHttps.Builder().client(okHttpClient);
            HttpUrl.f71452j.getClass();
            this.f80618b = client.url(HttpUrl.Companion.c("https://dns.google/dns-query")).bootstrapDnsHosts(b("8.8.8.8"), b("8.8.4.4"), b("2001:4860:4860::8888"), b("2001:4860:4860::8844")).includeIPv6(true).build();
            this.f80617a = new DnsOverHttps.Builder().client(okHttpClient).url(HttpUrl.Companion.c("https://cloudflare-dns.com/dns-query")).bootstrapDnsHosts(b("1.1.1.1"), b("1.0.0.1"), b("2606:4700:4700::1111"), b("2606:4700:4700::1001")).includeIPv6(true).build();
        } catch (Exception e) {
            Log.e("GlobalDns", "DNS init failed, using system DNS", e);
            Dns dns2 = Dns.SYSTEM;
            this.f80617a = dns2;
            this.f80618b = dns2;
        }
    }

    public static c a() {
        if (f80616d == null) {
            synchronized (c.class) {
                try {
                    if (f80616d == null) {
                        f80616d = new c();
                    }
                } finally {
                }
            }
        }
        return f80616d;
    }

    public static InetAddress b(String str) {
        try {
            return InetAddress.getByName(str);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid bootstrap IP: ".concat(str), e);
        }
    }

    @Override // okhttp3.Dns
    public final List<InetAddress> lookup(String str) throws UnknownHostException {
        List<InetAddress> lookup;
        ConcurrentHashMap<String, a> concurrentHashMap = this.f80619c;
        a aVar = concurrentHashMap.get(str);
        if (aVar != null && System.currentTimeMillis() - aVar.f80621b <= 180000) {
            return aVar.f80620a;
        }
        try {
            try {
                try {
                    lookup = this.f80618b.lookup(str);
                } catch (UnknownHostException e) {
                    try {
                        if (u.c(EasyPlexApp.f57356g)) {
                            vt.a.f80298a.c("DNS resolution failed. Host=%s", str);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("event", "network_dns_failed");
                            jSONObject.put(U3.j.D, str);
                            String string = y5.a.f81040a.getString("track_panel", "");
                            if (TextUtils.isEmpty(string)) {
                                string = "b93ceff363742eae69148abb01e1d241";
                            }
                            j4.f e2 = j4.f.e(EasyPlexApp.f57356g, string);
                            if (!e2.g()) {
                                e2.i(jSONObject, "DNS_failed_CustomDNS", false);
                            }
                        }
                    } catch (Throwable th2) {
                        vt.a.a("MixpanelEventLogger").d(th2, "Failed to log Mixpanel event", new Object[0]);
                    }
                    UnknownHostException unknownHostException = new UnknownHostException(w0.l("All DNS resolvers failed: ", str));
                    unknownHostException.initCause(e);
                    throw unknownHostException;
                }
            } catch (Exception unused) {
                lookup = Dns.SYSTEM.lookup(str);
            }
        } catch (Exception unused2) {
            lookup = this.f80617a.lookup(str);
        }
        concurrentHashMap.put(str, new a(lookup));
        return lookup;
    }
}
