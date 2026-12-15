package com.stringcare.library;

import android.content.Context;
import android.util.Log;
import com.applovin.impl.vw;
import com.ironsource.U3;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.o;
import kotlin.text.s;
import ls.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rn.r;
import rn.z;
import tg.b;
import tg.e;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\b\u0010\tJ(\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/stringcare/library/SC;", "", "Landroid/content/Context;", "context", "", "key", "", "value", "jniObfuscateV3", "(Landroid/content/Context;Ljava/lang/String;[B)[B", "jniRevealV3", "library_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes7.dex */
public final class SC {

    /* renamed from: a, reason: collision with root package name */
    @Nullable
    public static Function0<? extends Context> f59374a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final ArrayList f59375b;

    static {
        System.loadLibrary("sc-native-lib");
        f59375b = new ArrayList();
    }

    @NotNull
    public static final String a(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        e version = e.f79081b;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(version, "version");
        Function0<? extends Context> function0 = f59374a;
        if (function0 == null) {
            Log.e("SC", "Library not initialized: SC.init(Context)");
            return value;
        }
        if (function0 == null) {
            Intrinsics.checkNotNullParameter("Context not defined yet.", "message");
            throw new StringcareException("Context not defined yet.");
        }
        Context context = function0.invoke();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        Charset forName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullParameter(value, "<this>");
        List<String> P = s.P(value, new String[]{" "}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (String str : P) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            if (!s.E(s.Z(str).toString())) {
                arrayList.add(s.Z(str).toString());
            }
        }
        ByteBuffer encode = forName.encode(z.Q(arrayList, " ", null, null, null, 62));
        byte[] bArr = new byte[encode.remaining()];
        encode.get(bArr);
        byte[] jniObfuscateV3 = new SC().jniObfuscateV3(context, b.a(context), bArr);
        ArrayList arrayList2 = new ArrayList(jniObfuscateV3.length);
        int length = jniObfuscateV3.length;
        for (int i2 = 0; i2 < length; i2 = vw.b(jniObfuscateV3[i2], arrayList2, i2, 1)) {
        }
        return o.q(o.q(arrayList2.toString(), U3.j.f50024d, ""), U3.j.e, "");
    }

    @NotNull
    public static final String b(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        e version = e.f79081b;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(version, "version");
        Function0<? extends Context> function0 = f59374a;
        if (function0 == null) {
            Log.e("SC", "Library not initialized: SC.init(Context)");
            return value;
        }
        if (function0 == null) {
            Intrinsics.checkNotNullParameter("Context not defined yet.", "message");
            throw new StringcareException("Context not defined yet.");
        }
        Context context = function0.invoke();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Intrinsics.checkNotNullParameter(value, "<this>");
            String b10 = a.f69835a.b(value);
            Intrinsics.checkNotNullExpressionValue(b10, "unescapeJava(this)");
            List P = s.P(b10, new String[]{", "}, 0, 6);
            ArrayList arrayList = new ArrayList(r.o(P, 10));
            Iterator it = P.iterator();
            while (it.hasNext()) {
                arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it.next())));
            }
            String str = new String(new SC().jniRevealV3(context, b.a(context), z.l0(arrayList)), Charsets.UTF_8);
            Intrinsics.checkNotNullParameter(str, "<this>");
            String b11 = a.f69835a.b(str);
            Intrinsics.checkNotNullExpressionValue(b11, "unescapeJava(this)");
            return b11;
        } catch (Exception unused) {
            return value;
        }
    }

    @NotNull
    public final native byte[] jniObfuscateV3(@NotNull Context context, @NotNull String key, @NotNull byte[] value);

    @NotNull
    public final native byte[] jniRevealV3(@NotNull Context context, @NotNull String key, @NotNull byte[] value);
}
