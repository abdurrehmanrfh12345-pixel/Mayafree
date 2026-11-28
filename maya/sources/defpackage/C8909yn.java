package defpackage;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Log;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: yn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8909yn implements InterfaceC6231o40 {
    public final /* synthetic */ int N;
    public boolean O;
    public int P;
    public Object Q;
    public Object R;

    public /* synthetic */ C8909yn() {
        this.N = 3;
    }

    public void a(C8874ye0 c8874ye0) {
        ((ArrayList) this.Q).add(c8874ye0);
        c8874ye0.c = 0;
        c8874ye0.d = 0;
        c8874ye0.e = 0;
        c8874ye0.f = 0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:12|(4:14|(2:16|(4:18|19|(1:21)(1:(1:24)(2:25|26))|22))|28|29)|30|31|(10:33|34|36|37|(6:39|(1:(1:42)(1:44))|45|46|48|49)(1:58)|43|45|46|48|49)|28|29) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0079, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    @Override // defpackage.InterfaceC6231o40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC6481p40 b(int i) {
        String str;
        int i2;
        int i3;
        String str2;
        int i4;
        C3648dl a;
        C3648dl c3648dl = null;
        if (!this.O) {
            return null;
        }
        int i5 = this.P;
        if (!CamcorderProfile.hasProfile(i5, i)) {
            return null;
        }
        HashMap hashMap = (HashMap) this.R;
        if (hashMap.containsKey(Integer.valueOf(i))) {
            return (InterfaceC6481p40) hashMap.get(Integer.valueOf(i));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 31) {
            EncoderProfiles a2 = AbstractC2169Uw.a((String) this.Q, i);
            if (a2 != null) {
                if (MX.a.b(C0103Az0.class) == null) {
                    try {
                        if (i6 >= 33) {
                            a = AbstractC6980r40.a(a2);
                        } else {
                            if (i6 < 31) {
                                throw new RuntimeException("Unable to call from(EncoderProfiles) on API " + i6 + ". Version 31 or higher required.");
                            }
                            a = AbstractC6731q40.a(a2);
                        }
                        c3648dl = a;
                    } catch (NullPointerException unused) {
                    }
                }
            }
            hashMap.put(Integer.valueOf(i), c3648dl);
            return c3648dl;
        }
        CamcorderProfile camcorderProfile = CamcorderProfile.get(i5, i);
        if (camcorderProfile != null) {
            int i7 = camcorderProfile.duration;
            int i8 = camcorderProfile.fileFormat;
            ArrayList arrayList = new ArrayList();
            int i9 = camcorderProfile.audioCodec;
            switch (i9) {
                case 1:
                    str = "audio/3gpp";
                    break;
                case 2:
                    str = "audio/amr-wb";
                    break;
                case 3:
                case 4:
                case 5:
                    str = "audio/mp4a-latm";
                    break;
                case 6:
                    str = "audio/vorbis";
                    break;
                case 7:
                    str = "audio/opus";
                    break;
                default:
                    str = "audio/none";
                    break;
            }
            String str3 = str;
            int i10 = camcorderProfile.audioBitRate;
            int i11 = camcorderProfile.audioSampleRate;
            int i12 = camcorderProfile.audioChannels;
            if (i9 != 3) {
                i2 = 5;
                i4 = i9 != 4 ? i9 != 5 ? -1 : 39 : 2;
                arrayList.add(new C3397cl(i9, i10, str3, i11, i12, i2));
                ArrayList arrayList2 = new ArrayList();
                i3 = camcorderProfile.videoCodec;
                switch (i3) {
                    case 1:
                        str2 = "video/3gpp";
                        break;
                    case 2:
                        str2 = "video/avc";
                        break;
                    case 3:
                        str2 = "video/mp4v-es";
                        break;
                    case 4:
                        str2 = "video/x-vnd.on2.vp8";
                        break;
                    case 5:
                        str2 = "video/hevc";
                        break;
                    case 6:
                        str2 = "video/x-vnd.on2.vp9";
                        break;
                    case 7:
                        str2 = "video/dolby-vision";
                        break;
                    case 8:
                        str2 = "video/av01";
                        break;
                    default:
                        str2 = "video/none";
                        break;
                }
                arrayList2.add(new C3898el(i3, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
                c3648dl = C3648dl.e(i7, i8, arrayList2, arrayList);
            }
            i2 = i4;
            arrayList.add(new C3397cl(i9, i10, str3, i11, i12, i2));
            ArrayList arrayList22 = new ArrayList();
            i3 = camcorderProfile.videoCodec;
            switch (i3) {
            }
            arrayList22.add(new C3898el(i3, str2, camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
            c3648dl = C3648dl.e(i7, i8, arrayList22, arrayList);
        }
        hashMap.put(Integer.valueOf(i), c3648dl);
        return c3648dl;
    }

    public C8909yn c() {
        AbstractC8082vT2.g("execute parameter required", ((MI1) this.Q) != null);
        return new C8909yn(this, (C3605da0[]) this.R, this.O, this.P);
    }

    @Override // defpackage.InterfaceC6231o40
    public boolean d(int i) {
        if (this.O) {
            return CamcorderProfile.hasProfile(this.P, i);
        }
        return false;
    }

    public int e(boolean z) {
        if (this.O) {
            throw new IllegalStateException("commit already called");
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new C3298cM0());
            f(printWriter, true);
            printWriter.close();
        }
        this.O = true;
        C4526hF2 c4526hF2 = (C4526hF2) this.R;
        this.P = -1;
        if (!z) {
            c4526hF2.getClass();
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
        synchronized (((ArrayList) c4526hF2.O)) {
            if (!z) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
        return this.P;
    }

    public void f(PrintWriter printWriter, boolean z) {
        String str;
        if (z) {
            printWriter.print("  ");
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(this.P);
            printWriter.print(" mCommitted=");
            printWriter.println(this.O);
        }
        ArrayList arrayList = (ArrayList) this.Q;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print("  ");
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C8874ye0 c8874ye0 = (C8874ye0) arrayList.get(i);
            switch (c8874ye0.a) {
                case 0:
                    str = "NULL";
                    break;
                case 1:
                    str = "ADD";
                    break;
                case 2:
                    str = "REPLACE";
                    break;
                case 3:
                    str = "REMOVE";
                    break;
                case 4:
                    str = "HIDE";
                    break;
                case 5:
                    str = "SHOW";
                    break;
                case 6:
                    str = "DETACH";
                    break;
                case 7:
                    str = "ATTACH";
                    break;
                case 8:
                    str = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str = "cmd=" + c8874ye0.a;
                    break;
            }
            printWriter.print("  ");
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str);
            printWriter.print(" ");
            printWriter.println(c8874ye0.b);
            if (z) {
                if (c8874ye0.c != 0 || c8874ye0.d != 0) {
                    printWriter.print("  ");
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c8874ye0.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c8874ye0.d));
                }
                if (c8874ye0.e != 0 || c8874ye0.f != 0) {
                    printWriter.print("  ");
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c8874ye0.e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c8874ye0.f));
                }
            }
        }
    }

    public String toString() {
        switch (this.N) {
            case 0:
                StringBuilder sb = new StringBuilder(128);
                sb.append("BackStackEntry{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                if (this.P >= 0) {
                    sb.append(" #");
                    sb.append(this.P);
                }
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C8909yn(C8909yn c8909yn, C3605da0[] c3605da0Arr, boolean z, int i) {
        this.N = 4;
        this.R = c8909yn;
        this.Q = c3605da0Arr;
        boolean z2 = false;
        if (c3605da0Arr != null && z) {
            z2 = true;
        }
        this.O = z2;
        this.P = i;
    }

    public C8909yn(String str) {
        boolean z;
        int i;
        this.N = 1;
        this.R = new HashMap();
        this.Q = str;
        try {
            i = Integer.parseInt(str);
            z = true;
        } catch (NumberFormatException unused) {
            z = false;
            i = -1;
        }
        this.O = z;
        this.P = i;
    }

    public C8909yn(C4526hF2 c4526hF2) {
        this.N = 0;
        c4526hF2.w();
        this.Q = new ArrayList();
        this.P = -1;
        this.R = c4526hF2;
    }

    public C8909yn(int i, C9159zn c9159zn, boolean z, String str) {
        this.N = 2;
        this.P = i;
        this.Q = c9159zn;
        this.O = z;
        this.R = str;
    }
}
