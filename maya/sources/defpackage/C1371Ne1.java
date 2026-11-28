package defpackage;

import com.getmaya.android.agentic.ondevice.PocketTtsNative;
import java.util.Set;

/* renamed from: Ne1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1371Ne1 {
    public final long a;
    public final String b;
    public final Set c;
    public volatile boolean d;

    public C1371Ne1(long j, String str, Set set) {
        this.a = j;
        this.b = str;
        this.c = set;
    }

    public final boolean a(String str) {
        return !this.d && PocketTtsNative.nativeSetVoice(this.a, str) == 0 && PocketTtsNative.nativePrime(this.a) == 0;
    }

    public final D72 b(String str, String str2, InterfaceC0959Jf0 interfaceC0959Jf0) {
        if (this.d) {
            return new A72("closed");
        }
        if (PocketTtsNative.nativeSetVoice(this.a, str) != 0) {
            return new A72(AbstractC1815Rl1.g("no voice '", str, "'"));
        }
        int nativeSpeak = PocketTtsNative.nativeSpeak(this.a, str2.getBytes(GC.a), new C1267Me1(interfaceC0959Jf0));
        if (nativeSpeak == -7) {
            return B72.a;
        }
        if (nativeSpeak == 0) {
            return C8994z72.a;
        }
        if (nativeSpeak == 1) {
            return C72.a;
        }
        String nativeLastError = PocketTtsNative.nativeLastError(this.a);
        if (nativeLastError == null) {
            nativeLastError = "";
        }
        return new A72(AT0.d(nativeSpeak, "code ", " ", AbstractC1564Pa2.p0(120, nativeLastError)));
    }
}
