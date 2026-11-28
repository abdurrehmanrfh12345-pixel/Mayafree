package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.os.Build;
import android.os.SystemClock;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* renamed from: Ip, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0894Ip {
    public final String a;
    public final InterfaceC4667hp b;
    public volatile BluetoothGatt d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile F82 h;
    public volatile boolean i;
    public volatile C5839mV0 j;
    public volatile C5589lV0 k;
    public BluetoothGattCharacteristic m;
    public BluetoothGattCharacteristic n;
    public final C8167vp o;
    public final /* synthetic */ C1621Pp p;
    public final C4181ft c = AbstractC5607lZ2.a(Reader.READ_DONE, 0, 6);
    public volatile long g = SystemClock.elapsedRealtime();
    public volatile String l = "";

    public C0894Ip(C1621Pp c1621Pp, String str, InterfaceC4667hp interfaceC4667hp) {
        this.p = c1621Pp;
        this.a = str;
        this.b = interfaceC4667hp;
        this.o = new C8167vp(this, c1621Pp);
    }

    public static final void a(C0894Ip c0894Ip, UUID uuid, byte[] bArr) {
        C5839mV0 d;
        c0894Ip.getClass();
        C6089nV0 c6089nV0 = C6089nV0.a;
        if (uuid.equals(C6089nV0.g) && (d = C6089nV0.d(bArr)) != null) {
            c0894Ip.j = d;
            if (c0894Ip.i) {
                try {
                    InterfaceC0959Jf0 interfaceC0959Jf0 = c0894Ip.p.b;
                    if (interfaceC0959Jf0 != null) {
                        interfaceC0959Jf0.j(c0894Ip.a, d);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static EnumC6418op j(C5839mV0 c5839mV0, boolean z) {
        if (c5839mV0.b) {
            return null;
        }
        if (z && c5839mV0.f) {
            return EnumC6418op.W;
        }
        if (z && c5839mV0.c && !c5839mV0.d) {
            return EnumC6418op.V;
        }
        if (z && c5839mV0.e) {
            return EnumC6418op.Z;
        }
        return null;
    }

    public final EnumC6418op b() {
        return this.e ? EnumC6418op.Q : EnumC6418op.Z;
    }

    public final void c() {
        synchronized (this) {
            if (this.f) {
                return;
            }
            this.f = true;
            boolean z = this.i;
            this.i = false;
            this.e = true;
            F82 f82 = this.h;
            if (f82 != null) {
                f82.g(null);
            }
            BluetoothGatt bluetoothGatt = this.d;
            if (bluetoothGatt != null) {
                this.d = null;
                try {
                    bluetoothGatt.disconnect();
                } catch (Throwable unused) {
                }
                try {
                    bluetoothGatt.close();
                } catch (Throwable unused2) {
                }
            }
            this.p.e.remove(this.a, this);
            if (z) {
                try {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.p.c;
                    if (interfaceC0543Ff0 != null) {
                        interfaceC0543Ff0.l(this.a);
                    }
                } catch (Throwable unused3) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(byte[] bArr, CS cs) {
        C8417wp c8417wp;
        Object obj;
        int i;
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2;
        C0894Ip c0894Ip;
        C0894Ip c0894Ip2;
        C6089nV0 c6089nV0;
        C5839mV0 d;
        if (cs instanceof C8417wp) {
            c8417wp = (C8417wp) cs;
            int i2 = c8417wp.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8417wp.U = i2 - Integer.MIN_VALUE;
                obj = c8417wp.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8417wp.U;
                if (i != 0) {
                    LX2.c(obj);
                    BluetoothGattCharacteristic bluetoothGattCharacteristic3 = this.m;
                    if (bluetoothGattCharacteristic3 == null || (bluetoothGattCharacteristic = this.n) == null || !this.i) {
                        return null;
                    }
                    c8417wp.Q = this;
                    c8417wp.R = bluetoothGattCharacteristic;
                    c8417wp.U = 1;
                    obj = k(bluetoothGattCharacteristic3, bArr, c8417wp);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    bluetoothGattCharacteristic2 = bluetoothGattCharacteristic;
                    c0894Ip = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c6089nV0 = (C6089nV0) c8417wp.R;
                        c0894Ip2 = c8417wp.Q;
                        LX2.c(obj);
                        c6089nV0.getClass();
                        d = C6089nV0.d((byte[]) obj);
                        if (d != null) {
                            return null;
                        }
                        c0894Ip2.j = d;
                        c0894Ip2.g = SystemClock.elapsedRealtime();
                        return d;
                    }
                    bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) c8417wp.R;
                    c0894Ip = c8417wp.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                C6089nV0 c6089nV02 = C6089nV0.a;
                c8417wp.Q = c0894Ip;
                c8417wp.R = c6089nV02;
                c8417wp.U = 2;
                Serializable h = c0894Ip.h(bluetoothGattCharacteristic2, c8417wp);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                c0894Ip2 = c0894Ip;
                obj = h;
                c6089nV0 = c6089nV02;
                c6089nV0.getClass();
                d = C6089nV0.d((byte[]) obj);
                if (d != null) {
                }
            }
        }
        c8417wp = new C8417wp(this, cs);
        obj = c8417wp.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8417wp.U;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    public final void e() {
        do {
        } while (!(this.c.n() instanceof C8761yC));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(2:3|(5:5|6|7|(1:(1:10)(2:13|14))(3:15|16|(1:18)(2:19|(1:21)(3:22|(2:24|(1:26)(1:34))(1:35)|(2:31|(1:33)))))|11))|37|6|7|(0)(0)|11) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, CS cs) {
        C8917yp c8917yp;
        int i;
        boolean writeDescriptor;
        int writeDescriptor2;
        if (cs instanceof C8917yp) {
            c8917yp = (C8917yp) cs;
            int i2 = c8917yp.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8917yp.S = i2 - Integer.MIN_VALUE;
                Object obj = c8917yp.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8917yp.S;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true)) {
                        return c0589Fq2;
                    }
                    C6089nV0 c6089nV0 = C6089nV0.a;
                    BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(C6089nV0.j);
                    if (descriptor == null) {
                        return c0589Fq2;
                    }
                    e();
                    if (Build.VERSION.SDK_INT >= 33) {
                        writeDescriptor2 = bluetoothGatt.writeDescriptor(descriptor, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                        writeDescriptor = writeDescriptor2 == 0;
                    } else {
                        descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                        writeDescriptor = bluetoothGatt.writeDescriptor(descriptor);
                    }
                    if (writeDescriptor && !this.e) {
                        C8667xp c8667xp = new C8667xp(this, null);
                        c8917yp.S = 1;
                        if (AbstractC6067nP2.e(3000L, c8667xp, c8917yp) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return c0589Fq2;
            }
        }
        c8917yp = new C8917yp(this, cs);
        Object obj2 = c8917yp.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8917yp.S;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        return c0589Fq22;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:332|333|334|336|337) */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0612 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x063e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0559 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x049a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x030c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x07e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* JADX WARN: Type inference failed for: r10v34, types: [int] */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v71, types: [int] */
    /* JADX WARN: Type inference failed for: r3v76, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x05d9 -> B:134:0x05ea). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:338:0x030e -> B:302:0x0324). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:340:0x0321 -> B:302:0x0324). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum g(CS cs) {
        C0062Ap c0062Ap;
        int i;
        BluetoothDevice remoteLeDevice;
        C0894Ip c0894Ip;
        int i2;
        BluetoothGatt bluetoothGatt;
        BluetoothDevice bluetoothDevice;
        C0894Ip c0894Ip2;
        BluetoothGatt bluetoothGatt2;
        C4917ip c4917ip;
        BluetoothGatt bluetoothGatt3;
        C0894Ip c0894Ip3;
        C5668lp c5668lp;
        BluetoothGattCharacteristic characteristic;
        BluetoothGattCharacteristic characteristic2;
        BluetoothGattCharacteristic characteristic3;
        BluetoothGattCharacteristic characteristic4;
        BluetoothGattCharacteristic characteristic5;
        BluetoothGattCharacteristic characteristic6;
        EnumC6418op enumC6418op;
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2;
        BluetoothGattCharacteristic bluetoothGattCharacteristic3;
        BluetoothGattCharacteristic bluetoothGattCharacteristic4;
        C0894Ip c0894Ip4;
        BluetoothGattCharacteristic bluetoothGattCharacteristic5;
        byte[] bArr;
        C5589lV0 c5589lV0;
        EnumC6418op enumC6418op2;
        int i3;
        int i4;
        EnumC6418op enumC6418op3;
        byte[] bArr2;
        BluetoothGattCharacteristic bluetoothGattCharacteristic6;
        int i5;
        BluetoothGattCharacteristic bluetoothGattCharacteristic7;
        BluetoothGattCharacteristic bluetoothGattCharacteristic8;
        C6089nV0 c6089nV0;
        Serializable h;
        BluetoothGattCharacteristic bluetoothGattCharacteristic9;
        C5589lV0 c5589lV02;
        BluetoothGattCharacteristic bluetoothGattCharacteristic10;
        byte[] bArr3;
        C5839mV0 d;
        EnumC6418op enumC6418op4;
        BluetoothGattCharacteristic bluetoothGattCharacteristic11;
        int i6;
        C0062Ap c0062Ap2;
        int i7;
        int i8;
        int i9;
        C5589lV0 c5589lV03;
        BluetoothGattCharacteristic bluetoothGattCharacteristic12;
        byte[] bArr4;
        BluetoothGattCharacteristic bluetoothGattCharacteristic13;
        C0894Ip c0894Ip5;
        int i10;
        byte[] bArr5;
        C5589lV0 c5589lV04;
        C6089nV0 c6089nV02;
        Serializable h2;
        C5589lV0 c5589lV05;
        BluetoothGattCharacteristic bluetoothGattCharacteristic14;
        C0894Ip c0894Ip6;
        int i11;
        EnumC6418op j;
        byte[] bArr6;
        boolean z;
        byte[] bArr7;
        byte[] b;
        byte[] bArr8;
        C5589lV0 c5589lV06;
        BluetoothGattCharacteristic bluetoothGattCharacteristic15;
        int i12;
        BluetoothGattCharacteristic bluetoothGattCharacteristic16;
        C0894Ip c0894Ip7;
        byte[] bArr9;
        boolean z2;
        C6089nV0 c6089nV03;
        byte[] bArr10;
        boolean z3;
        C5839mV0 d2;
        C5839mV0 c5839mV0;
        C0894Ip c0894Ip8;
        BluetoothGattCharacteristic bluetoothGattCharacteristic17;
        byte[] bArr11;
        C5589lV0 c5589lV07;
        boolean z4;
        byte[] bArr12;
        C6089nV0 c6089nV04;
        byte[] bArr13;
        C0894Ip c0894Ip9;
        String str;
        byte[] b2;
        boolean z5;
        byte[] bArr14;
        String str2;
        if (cs instanceof C0062Ap) {
            c0062Ap = (C0062Ap) cs;
            int i13 = c0062Ap.e0;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c0062Ap.e0 = i13 - Integer.MIN_VALUE;
                Object obj = c0062Ap.c0;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0062Ap.e0;
                EnumC6418op enumC6418op5 = EnumC6418op.T;
                EnumC6418op enumC6418op6 = EnumC6418op.S;
                EnumC6418op enumC6418op7 = EnumC6418op.O;
                EnumC6418op enumC6418op8 = EnumC6418op.Q;
                EnumC6418op enumC6418op9 = EnumC6418op.Z;
                EnumC6418op enumC6418op10 = EnumC6418op.R;
                switch (i) {
                    case 0:
                        LX2.c(obj);
                        BluetoothAdapter b3 = this.p.b();
                        if (b3 == null) {
                            return EnumC6418op.N;
                        }
                        try {
                            try {
                                remoteLeDevice = Build.VERSION.SDK_INT >= 33 ? b3.getRemoteLeDevice(this.a, 0) : b3.getRemoteDevice(this.a);
                                c0894Ip = this;
                                i2 = 1;
                                if (i2 < 3) {
                                    c0894Ip.e();
                                    c0894Ip.e = false;
                                    try {
                                        bluetoothGatt = remoteLeDevice.connectGatt(c0894Ip.p.a, false, c0894Ip.o, 2);
                                        if (bluetoothGatt == null) {
                                            return enumC6418op9;
                                        }
                                        c0894Ip.d = bluetoothGatt;
                                        c0062Ap.Q = c0894Ip;
                                        c0062Ap.R = remoteLeDevice;
                                        c0062Ap.S = bluetoothGatt;
                                        c0062Ap.Z = i2;
                                        c0062Ap.e0 = 1;
                                        Object e = AbstractC6067nP2.e(6000L, new C7667tp(c0894Ip, null), c0062Ap);
                                        if (e == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        bluetoothDevice = remoteLeDevice;
                                        obj = e;
                                        c4917ip = (C4917ip) obj;
                                        if (c4917ip != null || !c4917ip.a) {
                                            bluetoothGatt3 = c0894Ip.d;
                                            if (bluetoothGatt3 != null) {
                                                c0894Ip.d = null;
                                                bluetoothGatt3.disconnect();
                                                bluetoothGatt3.close();
                                            }
                                            if (c4917ip == null) {
                                                return enumC6418op8;
                                            }
                                            if (i2 < 2) {
                                                c0062Ap.Q = c0894Ip;
                                                c0062Ap.R = bluetoothDevice;
                                                c0062Ap.S = null;
                                                c0062Ap.Z = i2;
                                                c0062Ap.e0 = 2;
                                                if (AbstractC4040fJ2.d(400L, c0062Ap) == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                            }
                                            remoteLeDevice = bluetoothDevice;
                                            i2++;
                                            if (i2 < 3) {
                                                bluetoothGatt = null;
                                            }
                                        }
                                        if (bluetoothGatt == null) {
                                            return enumC6418op8;
                                        }
                                        c0062Ap.Q = c0894Ip;
                                        c0062Ap.R = bluetoothGatt;
                                        c0062Ap.S = null;
                                        c0062Ap.e0 = 3;
                                        if (AbstractC4040fJ2.d(120L, c0062Ap) == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        c0894Ip2 = c0894Ip;
                                        bluetoothGatt2 = bluetoothGatt;
                                        if (bluetoothGatt2.discoverServices()) {
                                            return c0894Ip2.b();
                                        }
                                        if (c0894Ip2.e) {
                                            c0894Ip3 = c0894Ip2;
                                            obj = null;
                                            c5668lp = (C5668lp) obj;
                                            if (c5668lp == null) {
                                                return c0894Ip3.b();
                                            }
                                            if (c5668lp.a != 0) {
                                                return enumC6418op9;
                                            }
                                            BluetoothGattService service = bluetoothGatt2.getService(C6089nV0.b);
                                            if (service == null || (characteristic = service.getCharacteristic(C6089nV0.c)) == null || (characteristic2 = service.getCharacteristic(C6089nV0.d)) == null || (characteristic3 = service.getCharacteristic(C6089nV0.e)) == null || (characteristic4 = service.getCharacteristic(C6089nV0.f)) == null || (characteristic5 = service.getCharacteristic(C6089nV0.g)) == null || (characteristic6 = service.getCharacteristic(C6089nV0.h)) == null) {
                                                return enumC6418op10;
                                            }
                                            enumC6418op = enumC6418op8;
                                            BluetoothGattCharacteristic characteristic7 = service.getCharacteristic(C6089nV0.i);
                                            c0894Ip3.m = characteristic4;
                                            c0894Ip3.n = characteristic5;
                                            c0062Ap.Q = c0894Ip3;
                                            c0062Ap.R = characteristic;
                                            c0062Ap.S = characteristic2;
                                            c0062Ap.T = characteristic3;
                                            c0062Ap.U = characteristic5;
                                            c0062Ap.V = characteristic6;
                                            c0062Ap.W = characteristic7;
                                            c0062Ap.e0 = 5;
                                            if (c0894Ip3.f(bluetoothGatt2, characteristic5, c0062Ap) == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            bluetoothGattCharacteristic = characteristic6;
                                            bluetoothGattCharacteristic2 = characteristic7;
                                            c0062Ap.Q = c0894Ip3;
                                            c0062Ap.R = characteristic2;
                                            c0062Ap.S = characteristic3;
                                            c0062Ap.T = characteristic5;
                                            c0062Ap.U = bluetoothGattCharacteristic;
                                            c0062Ap.V = bluetoothGattCharacteristic2;
                                            c0062Ap.W = null;
                                            c0062Ap.e0 = 6;
                                            obj = c0894Ip3.h(characteristic, c0062Ap);
                                            if (obj != enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            bluetoothGattCharacteristic3 = characteristic3;
                                            bluetoothGattCharacteristic4 = bluetoothGattCharacteristic2;
                                            c0894Ip4 = c0894Ip3;
                                            bluetoothGattCharacteristic5 = characteristic5;
                                            bArr = (byte[]) obj;
                                            if (bArr != null) {
                                                return c0894Ip4.b();
                                            }
                                            C6089nV0 c6089nV05 = C6089nV0.a;
                                            if (bArr.length != 0) {
                                                String str3 = new String(bArr, GC.a);
                                                String e2 = C6089nV0.e(str3, "id");
                                                String obj2 = e2 != null ? AbstractC1564Pa2.s0(e2).toString() : null;
                                                if (obj2 == null) {
                                                    obj2 = "";
                                                }
                                                if (C6089nV0.n.e(obj2)) {
                                                    String upperCase = obj2.toUpperCase(Locale.ROOT);
                                                    String e3 = C6089nV0.e(str3, "name");
                                                    String str4 = e3 == null ? "" : e3;
                                                    String e4 = C6089nV0.e(str3, "fw");
                                                    String str5 = e4 == null ? "" : e4;
                                                    Integer c = C6089nV0.c(str3, "ch");
                                                    if (c != null) {
                                                        i3 = c.intValue();
                                                        enumC6418op2 = enumC6418op5;
                                                    } else {
                                                        enumC6418op2 = enumC6418op5;
                                                        i3 = 8;
                                                    }
                                                    int l = BU2.l(i3, 1, 8);
                                                    Integer c2 = C6089nV0.c(str3, "v");
                                                    c5589lV0 = new C5589lV0(l, c2 != null ? c2.intValue() : 0, upperCase, str4, str5, Pattern.compile("\"default\"\\s*:\\s*true").matcher(str3).find());
                                                    if (c5589lV0 != null) {
                                                        return enumC6418op10;
                                                    }
                                                    if (c5589lV0.e < 3 || bluetoothGattCharacteristic4 == null) {
                                                        return EnumC6418op.Y;
                                                    }
                                                    InterfaceC4667hp interfaceC4667hp = c0894Ip4.b;
                                                    boolean z6 = interfaceC4667hp instanceof C4416gp;
                                                    if (z6 && ((C4416gp) interfaceC4667hp).b && !c5589lV0.f) {
                                                        return EnumC6418op.X;
                                                    }
                                                    i4 = z6 ? 1 : 2;
                                                    if (!z6) {
                                                        enumC6418op3 = enumC6418op6;
                                                        if (!(interfaceC4667hp instanceof C4165fp)) {
                                                            throw new RuntimeException();
                                                        }
                                                        String lowerCase = AbstractC1564Pa2.s0(((C4165fp) interfaceC4667hp).a).toString().toLowerCase(Locale.ROOT);
                                                        byte[] bytes = !C6089nV0.m.e(lowerCase) ? null : lowerCase.getBytes(GC.b);
                                                        if (bytes == null) {
                                                            return enumC6418op2;
                                                        }
                                                        BluetoothGattCharacteristic bluetoothGattCharacteristic18 = bluetoothGattCharacteristic4;
                                                        bArr2 = bytes;
                                                        bluetoothGattCharacteristic6 = bluetoothGattCharacteristic18;
                                                        BluetoothGattCharacteristic bluetoothGattCharacteristic19 = bluetoothGattCharacteristic;
                                                        i5 = z6 ? 1 : 0;
                                                        bluetoothGattCharacteristic7 = bluetoothGattCharacteristic19;
                                                        c6089nV0 = C6089nV0.a;
                                                        c0062Ap.Q = c0894Ip4;
                                                        c0062Ap.R = characteristic2;
                                                        c0062Ap.S = bluetoothGattCharacteristic3;
                                                        c0062Ap.T = bluetoothGattCharacteristic5;
                                                        c0062Ap.U = bluetoothGattCharacteristic7;
                                                        c0062Ap.V = bluetoothGattCharacteristic6;
                                                        c0062Ap.W = c5589lV0;
                                                        c0062Ap.X = bArr2;
                                                        c0062Ap.Y = c6089nV0;
                                                        c0062Ap.Z = i5;
                                                        c0062Ap.a0 = i4;
                                                        c0062Ap.e0 = 8;
                                                        h = c0894Ip4.h(bluetoothGattCharacteristic5, c0062Ap);
                                                        if (h != enumC7579tT) {
                                                        }
                                                    } else {
                                                        if (((C4416gp) interfaceC4667hp).a.length() == 0) {
                                                            return enumC6418op6;
                                                        }
                                                        RV rv = AbstractC7349sY.a;
                                                        enumC6418op3 = enumC6418op6;
                                                        C0166Bp c0166Bp = new C0166Bp(c0894Ip4, c5589lV0, null);
                                                        c0062Ap.Q = c0894Ip4;
                                                        c0062Ap.R = characteristic2;
                                                        c0062Ap.S = bluetoothGattCharacteristic3;
                                                        c0062Ap.T = bluetoothGattCharacteristic5;
                                                        c0062Ap.U = bluetoothGattCharacteristic;
                                                        c0062Ap.V = bluetoothGattCharacteristic4;
                                                        c0062Ap.W = c5589lV0;
                                                        c0062Ap.Z = z6 ? 1 : 0;
                                                        c0062Ap.a0 = i4;
                                                        c0062Ap.e0 = 7;
                                                        Object h3 = KX2.h(rv, c0166Bp, c0062Ap);
                                                        if (h3 == enumC7579tT) {
                                                            return enumC7579tT;
                                                        }
                                                        obj = h3;
                                                        bluetoothGattCharacteristic8 = bluetoothGattCharacteristic;
                                                        i5 = z6 ? 1 : 0;
                                                        bArr3 = (byte[]) obj;
                                                        if (bArr3 != null) {
                                                            return enumC6418op9;
                                                        }
                                                        bluetoothGattCharacteristic7 = bluetoothGattCharacteristic8;
                                                        bluetoothGattCharacteristic6 = bluetoothGattCharacteristic4;
                                                        bArr2 = bArr3;
                                                        c6089nV0 = C6089nV0.a;
                                                        c0062Ap.Q = c0894Ip4;
                                                        c0062Ap.R = characteristic2;
                                                        c0062Ap.S = bluetoothGattCharacteristic3;
                                                        c0062Ap.T = bluetoothGattCharacteristic5;
                                                        c0062Ap.U = bluetoothGattCharacteristic7;
                                                        c0062Ap.V = bluetoothGattCharacteristic6;
                                                        c0062Ap.W = c5589lV0;
                                                        c0062Ap.X = bArr2;
                                                        c0062Ap.Y = c6089nV0;
                                                        c0062Ap.Z = i5;
                                                        c0062Ap.a0 = i4;
                                                        c0062Ap.e0 = 8;
                                                        h = c0894Ip4.h(bluetoothGattCharacteristic5, c0062Ap);
                                                        if (h != enumC7579tT) {
                                                            return enumC7579tT;
                                                        }
                                                        bluetoothGattCharacteristic9 = characteristic2;
                                                        c5589lV02 = c5589lV0;
                                                        bluetoothGattCharacteristic10 = bluetoothGattCharacteristic7;
                                                        obj = h;
                                                        c6089nV0.getClass();
                                                        d = C6089nV0.d((byte[]) obj);
                                                        if (d != null) {
                                                            return c0894Ip4.b();
                                                        }
                                                        if (i5 != 0) {
                                                            i6 = i4;
                                                            enumC6418op4 = enumC6418op10;
                                                            bluetoothGattCharacteristic11 = bluetoothGattCharacteristic9;
                                                            c0062Ap2 = c0062Ap;
                                                            i7 = i5;
                                                            i8 = 0;
                                                            if (d.e || i8 >= 4) {
                                                                C5589lV0 c5589lV08 = c5589lV02;
                                                                c0894Ip4.getClass();
                                                                j = j(d, true);
                                                                if (j == null) {
                                                                    return j;
                                                                }
                                                                i5 = i7;
                                                                c0062Ap = c0062Ap2;
                                                                i4 = i6;
                                                                c5589lV02 = c5589lV08;
                                                                c0062Ap.Q = c0894Ip4;
                                                                c0062Ap.R = bluetoothGattCharacteristic3;
                                                                c0062Ap.S = bluetoothGattCharacteristic5;
                                                                c0062Ap.T = bluetoothGattCharacteristic10;
                                                                c0062Ap.U = bluetoothGattCharacteristic6;
                                                                c0062Ap.V = c5589lV02;
                                                                c0062Ap.W = bArr2;
                                                                c0062Ap.X = null;
                                                                c0062Ap.Y = null;
                                                                c0062Ap.Z = i5;
                                                                c0062Ap.a0 = i4;
                                                                c0062Ap.e0 = 11;
                                                                obj = c0894Ip4.h(bluetoothGattCharacteristic11, c0062Ap);
                                                                if (obj != enumC7579tT) {
                                                                    return enumC7579tT;
                                                                }
                                                                C5589lV0 c5589lV09 = c5589lV02;
                                                                bluetoothGattCharacteristic13 = bluetoothGattCharacteristic6;
                                                                c0894Ip5 = c0894Ip4;
                                                                i10 = i4;
                                                                bArr5 = bArr2;
                                                                c5589lV04 = c5589lV09;
                                                                bArr6 = (byte[]) obj;
                                                                if (bArr6 != null) {
                                                                    return c0894Ip5.b();
                                                                }
                                                                C6089nV0 c6089nV06 = C6089nV0.a;
                                                                if (i10 != 1 && i10 != 2) {
                                                                    bArr7 = null;
                                                                    z = false;
                                                                } else if (bArr5 == null || bArr5.length != 32 || bArr6.length != 16 || (b = C6089nV0.b(bArr5, bArr6)) == null) {
                                                                    z = false;
                                                                    bArr7 = null;
                                                                } else {
                                                                    z = false;
                                                                    bArr7 = AbstractC6140ni.D(new byte[]{(byte) i10}, Arrays.copyOf(b, 16));
                                                                }
                                                                if (bArr7 == null) {
                                                                    return enumC6418op9;
                                                                }
                                                                c0062Ap.Q = c0894Ip5;
                                                                c0062Ap.R = bluetoothGattCharacteristic5;
                                                                c0062Ap.S = bluetoothGattCharacteristic10;
                                                                c0062Ap.T = bluetoothGattCharacteristic13;
                                                                c0062Ap.U = c5589lV04;
                                                                c0062Ap.V = bArr5;
                                                                c0062Ap.W = bArr6;
                                                                c0062Ap.Z = i5;
                                                                c0062Ap.e0 = 12;
                                                                Object k = c0894Ip5.k(bluetoothGattCharacteristic3, bArr7, c0062Ap);
                                                                if (k == enumC7579tT) {
                                                                    return enumC7579tT;
                                                                }
                                                                bArr8 = bArr5;
                                                                c5589lV06 = c5589lV04;
                                                                bluetoothGattCharacteristic15 = bluetoothGattCharacteristic13;
                                                                i12 = i5;
                                                                bluetoothGattCharacteristic16 = bluetoothGattCharacteristic10;
                                                                c0894Ip7 = c0894Ip5;
                                                                bArr9 = bArr6;
                                                                obj = k;
                                                                z2 = z;
                                                                if (((Boolean) obj).booleanValue()) {
                                                                    return c0894Ip7.b();
                                                                }
                                                                c6089nV03 = C6089nV0.a;
                                                                c0062Ap.Q = c0894Ip7;
                                                                c0062Ap.R = bluetoothGattCharacteristic16;
                                                                c0062Ap.S = bluetoothGattCharacteristic15;
                                                                c0062Ap.T = c5589lV06;
                                                                c0062Ap.U = bArr8;
                                                                c0062Ap.V = bArr9;
                                                                c0062Ap.W = c6089nV03;
                                                                c0062Ap.Z = i12;
                                                                c0062Ap.e0 = 13;
                                                                obj = c0894Ip7.h(bluetoothGattCharacteristic5, c0062Ap);
                                                                if (obj == enumC7579tT) {
                                                                    return enumC7579tT;
                                                                }
                                                                bArr10 = bArr8;
                                                                z3 = z2;
                                                                c6089nV03.getClass();
                                                                d2 = C6089nV0.d((byte[]) obj);
                                                                if (d2 != null) {
                                                                    return c0894Ip7.b();
                                                                }
                                                                boolean z7 = z3;
                                                                if (!d2.b) {
                                                                    if (i12 != 0) {
                                                                        z7 = true;
                                                                    }
                                                                    c0894Ip7.getClass();
                                                                    EnumC6418op j2 = j(d2, z7);
                                                                    return j2 == null ? i12 != 0 ? enumC6418op3 : d2.c ? EnumC6418op.U : enumC6418op2 : j2;
                                                                }
                                                                c0062Ap.Q = c0894Ip7;
                                                                c0062Ap.R = bluetoothGattCharacteristic15;
                                                                c0062Ap.S = c5589lV06;
                                                                c0062Ap.T = bArr10;
                                                                c0062Ap.U = bArr9;
                                                                c0062Ap.V = d2;
                                                                c0062Ap.W = null;
                                                                c0062Ap.e0 = 14;
                                                                Serializable h4 = c0894Ip7.h(bluetoothGattCharacteristic16, c0062Ap);
                                                                if (h4 == enumC7579tT) {
                                                                    return enumC7579tT;
                                                                }
                                                                c5839mV0 = d2;
                                                                c0894Ip8 = c0894Ip7;
                                                                obj = h4;
                                                                bluetoothGattCharacteristic17 = bluetoothGattCharacteristic15;
                                                                bArr11 = bArr10;
                                                                c5589lV07 = c5589lV06;
                                                                z4 = z3;
                                                                bArr12 = (byte[]) obj;
                                                                if (bArr12 != null) {
                                                                    return c0894Ip8.b();
                                                                }
                                                                c6089nV04 = C6089nV0.a;
                                                                byte[] copyOf = (bArr11 == null || bArr11.length != 32 || bArr9 == null || bArr9.length != 16 || (b2 = C6089nV0.b(bArr11, AbstractC6140ni.D(C6089nV0.k, bArr9))) == null) ? null : Arrays.copyOf(b2, 16);
                                                                if (copyOf == null || !MessageDigest.isEqual(bArr12, copyOf)) {
                                                                    return enumC6418op4;
                                                                }
                                                                InterfaceC4667hp interfaceC4667hp2 = c0894Ip8.b;
                                                                if (interfaceC4667hp2 instanceof C4165fp) {
                                                                    str = ((C4165fp) interfaceC4667hp2).a;
                                                                    c0894Ip9 = c0894Ip8;
                                                                    c0894Ip8.l = str;
                                                                    c0894Ip9.j = c5839mV0;
                                                                    c0894Ip9.k = c5589lV07;
                                                                    if (!c0894Ip9.e) {
                                                                        return enumC6418op;
                                                                    }
                                                                    c0894Ip9.i = true;
                                                                    c0894Ip9.g = SystemClock.elapsedRealtime();
                                                                    return null;
                                                                }
                                                                if (!(interfaceC4667hp2 instanceof C4416gp)) {
                                                                    throw new RuntimeException();
                                                                }
                                                                c0062Ap.Q = c0894Ip8;
                                                                c0062Ap.R = c5589lV07;
                                                                c0062Ap.S = c5839mV0;
                                                                c0062Ap.T = c0894Ip8;
                                                                c0062Ap.U = c6089nV04;
                                                                c0062Ap.V = bArr11;
                                                                c0062Ap.W = bArr9;
                                                                c0062Ap.e0 = 15;
                                                                obj = c0894Ip8.h(bluetoothGattCharacteristic17, c0062Ap);
                                                                if (obj == enumC7579tT) {
                                                                    return enumC7579tT;
                                                                }
                                                                bArr13 = bArr9;
                                                                c0894Ip9 = c0894Ip8;
                                                                z5 = z4;
                                                                bArr14 = (byte[]) obj;
                                                                if (bArr14 != null) {
                                                                    return c0894Ip9.b();
                                                                }
                                                                c6089nV04.getClass();
                                                                if (bArr11 != null && bArr11.length == 32 && bArr13 != null && bArr13.length == 16 && bArr14.length == 16) {
                                                                    int length = bArr14.length;
                                                                    ?? r3 = z5;
                                                                    while (true) {
                                                                        if (r3 < length) {
                                                                            if (bArr14[r3] == 0) {
                                                                                r3++;
                                                                            } else {
                                                                                byte[] b4 = C6089nV0.b(bArr11, AbstractC6140ni.D(C6089nV0.l, bArr13));
                                                                                if (b4 != null) {
                                                                                    byte[] bArr15 = new byte[16];
                                                                                    for (?? r10 = z5; r10 < 16; r10++) {
                                                                                        bArr15[r10] = (byte) (bArr14[r10] ^ b4[r10]);
                                                                                    }
                                                                                    str2 = AbstractC6140ni.y(bArr15, "", null, null, ZR0.e0, 30);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                str2 = null;
                                                                if (str2 == null) {
                                                                    return enumC6418op4;
                                                                }
                                                                str = str2;
                                                                c0894Ip8.l = str;
                                                                c0894Ip9.j = c5839mV0;
                                                                c0894Ip9.k = c5589lV07;
                                                                if (!c0894Ip9.e) {
                                                                }
                                                            } else {
                                                                c0062Ap2.Q = c0894Ip4;
                                                                c0062Ap2.R = bluetoothGattCharacteristic11;
                                                                c0062Ap2.S = bluetoothGattCharacteristic3;
                                                                c0062Ap2.T = bluetoothGattCharacteristic5;
                                                                c0062Ap2.U = bluetoothGattCharacteristic10;
                                                                c0062Ap2.V = bluetoothGattCharacteristic6;
                                                                c0062Ap2.W = c5589lV02;
                                                                c0062Ap2.X = bArr2;
                                                                c0062Ap2.Y = null;
                                                                c0062Ap2.Z = i7;
                                                                c0062Ap2.a0 = i6;
                                                                c0062Ap2.b0 = i8;
                                                                c0062Ap2.e0 = 9;
                                                                C5589lV0 c5589lV010 = c5589lV02;
                                                                if (AbstractC4040fJ2.d(1200L, c0062Ap2) == enumC7579tT) {
                                                                    return enumC7579tT;
                                                                }
                                                                bluetoothGattCharacteristic12 = bluetoothGattCharacteristic6;
                                                                bArr4 = bArr2;
                                                                c5589lV03 = c5589lV010;
                                                                C0062Ap c0062Ap3 = c0062Ap2;
                                                                i9 = i7;
                                                                c0062Ap = c0062Ap3;
                                                                c6089nV02 = C6089nV0.a;
                                                                c0062Ap.Q = c0894Ip4;
                                                                c0062Ap.R = bluetoothGattCharacteristic11;
                                                                c0062Ap.S = bluetoothGattCharacteristic3;
                                                                c0062Ap.T = bluetoothGattCharacteristic5;
                                                                c0062Ap.U = bluetoothGattCharacteristic10;
                                                                c0062Ap.V = bluetoothGattCharacteristic12;
                                                                c0062Ap.W = c5589lV03;
                                                                c0062Ap.X = bArr4;
                                                                c0062Ap.Y = c6089nV02;
                                                                c0062Ap.Z = i9;
                                                                c0062Ap.a0 = i6;
                                                                c0062Ap.b0 = i8;
                                                                c0062Ap.e0 = 10;
                                                                h2 = c0894Ip4.h(bluetoothGattCharacteristic5, c0062Ap);
                                                                if (h2 != enumC7579tT) {
                                                                    return enumC7579tT;
                                                                }
                                                                BluetoothGattCharacteristic bluetoothGattCharacteristic20 = bluetoothGattCharacteristic5;
                                                                c5589lV05 = c5589lV03;
                                                                bluetoothGattCharacteristic6 = bluetoothGattCharacteristic12;
                                                                obj = h2;
                                                                bluetoothGattCharacteristic14 = bluetoothGattCharacteristic20;
                                                                int i14 = i8;
                                                                c0894Ip6 = c0894Ip4;
                                                                i11 = i14;
                                                                int i15 = i9;
                                                                c0062Ap2 = c0062Ap;
                                                                i7 = i15;
                                                                c6089nV02.getClass();
                                                                d = C6089nV0.d((byte[]) obj);
                                                                if (d != null) {
                                                                    return c0894Ip6.b();
                                                                }
                                                                bArr2 = bArr4;
                                                                c5589lV02 = c5589lV05;
                                                                bluetoothGattCharacteristic5 = bluetoothGattCharacteristic14;
                                                                C0894Ip c0894Ip10 = c0894Ip6;
                                                                i8 = i11 + 1;
                                                                c0894Ip4 = c0894Ip10;
                                                                if (d.e) {
                                                                }
                                                                C5589lV0 c5589lV082 = c5589lV02;
                                                                c0894Ip4.getClass();
                                                                j = j(d, true);
                                                                if (j == null) {
                                                                }
                                                            }
                                                        } else {
                                                            enumC6418op4 = enumC6418op10;
                                                            bluetoothGattCharacteristic11 = bluetoothGattCharacteristic9;
                                                            c0062Ap.Q = c0894Ip4;
                                                            c0062Ap.R = bluetoothGattCharacteristic3;
                                                            c0062Ap.S = bluetoothGattCharacteristic5;
                                                            c0062Ap.T = bluetoothGattCharacteristic10;
                                                            c0062Ap.U = bluetoothGattCharacteristic6;
                                                            c0062Ap.V = c5589lV02;
                                                            c0062Ap.W = bArr2;
                                                            c0062Ap.X = null;
                                                            c0062Ap.Y = null;
                                                            c0062Ap.Z = i5;
                                                            c0062Ap.a0 = i4;
                                                            c0062Ap.e0 = 11;
                                                            obj = c0894Ip4.h(bluetoothGattCharacteristic11, c0062Ap);
                                                            if (obj != enumC7579tT) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            enumC6418op2 = enumC6418op5;
                                            c5589lV0 = null;
                                            if (c5589lV0 != null) {
                                            }
                                        } else {
                                            C9167zp c9167zp = new C9167zp(c0894Ip2, null);
                                            c0062Ap.Q = c0894Ip2;
                                            c0062Ap.R = bluetoothGatt2;
                                            c0062Ap.e0 = 4;
                                            obj = AbstractC6067nP2.e(5000L, c9167zp, c0062Ap);
                                            if (obj == enumC7579tT) {
                                                return enumC7579tT;
                                            }
                                            c0894Ip3 = c0894Ip2;
                                            c5668lp = (C5668lp) obj;
                                            if (c5668lp == null) {
                                            }
                                        }
                                    } catch (SecurityException unused) {
                                        return enumC6418op7;
                                    }
                                }
                            } catch (IllegalArgumentException unused2) {
                                return enumC6418op9;
                            }
                        } catch (SecurityException unused3) {
                            return enumC6418op7;
                        }
                        break;
                    case 1:
                        i2 = c0062Ap.Z;
                        BluetoothGatt bluetoothGatt4 = (BluetoothGatt) c0062Ap.S;
                        BluetoothDevice bluetoothDevice2 = (BluetoothDevice) c0062Ap.R;
                        C0894Ip c0894Ip11 = c0062Ap.Q;
                        LX2.c(obj);
                        bluetoothGatt = bluetoothGatt4;
                        bluetoothDevice = bluetoothDevice2;
                        c0894Ip = c0894Ip11;
                        c4917ip = (C4917ip) obj;
                        if (c4917ip != null) {
                            break;
                        }
                        bluetoothGatt3 = c0894Ip.d;
                        if (bluetoothGatt3 != null) {
                        }
                        if (c4917ip == null) {
                        }
                        break;
                    case 2:
                        i2 = c0062Ap.Z;
                        bluetoothDevice = (BluetoothDevice) c0062Ap.R;
                        c0894Ip = c0062Ap.Q;
                        LX2.c(obj);
                        remoteLeDevice = bluetoothDevice;
                        i2++;
                        if (i2 < 3) {
                        }
                        break;
                    case 3:
                        bluetoothGatt2 = (BluetoothGatt) c0062Ap.R;
                        c0894Ip2 = c0062Ap.Q;
                        LX2.c(obj);
                        if (bluetoothGatt2.discoverServices()) {
                        }
                        break;
                    case 4:
                        bluetoothGatt2 = (BluetoothGatt) c0062Ap.R;
                        c0894Ip2 = c0062Ap.Q;
                        LX2.c(obj);
                        c0894Ip3 = c0894Ip2;
                        c5668lp = (C5668lp) obj;
                        if (c5668lp == null) {
                        }
                        break;
                    case 5:
                        bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) c0062Ap.W;
                        bluetoothGattCharacteristic = (BluetoothGattCharacteristic) c0062Ap.V;
                        characteristic5 = (BluetoothGattCharacteristic) c0062Ap.U;
                        characteristic3 = (BluetoothGattCharacteristic) c0062Ap.T;
                        characteristic2 = (BluetoothGattCharacteristic) c0062Ap.S;
                        characteristic = (BluetoothGattCharacteristic) c0062Ap.R;
                        c0894Ip3 = c0062Ap.Q;
                        LX2.c(obj);
                        enumC6418op = enumC6418op8;
                        c0062Ap.Q = c0894Ip3;
                        c0062Ap.R = characteristic2;
                        c0062Ap.S = characteristic3;
                        c0062Ap.T = characteristic5;
                        c0062Ap.U = bluetoothGattCharacteristic;
                        c0062Ap.V = bluetoothGattCharacteristic2;
                        c0062Ap.W = null;
                        c0062Ap.e0 = 6;
                        obj = c0894Ip3.h(characteristic, c0062Ap);
                        if (obj != enumC7579tT) {
                        }
                        break;
                    case 6:
                        BluetoothGattCharacteristic bluetoothGattCharacteristic21 = (BluetoothGattCharacteristic) c0062Ap.V;
                        bluetoothGattCharacteristic = (BluetoothGattCharacteristic) c0062Ap.U;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic22 = (BluetoothGattCharacteristic) c0062Ap.T;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic23 = (BluetoothGattCharacteristic) c0062Ap.S;
                        characteristic2 = (BluetoothGattCharacteristic) c0062Ap.R;
                        C0894Ip c0894Ip12 = c0062Ap.Q;
                        LX2.c(obj);
                        bluetoothGattCharacteristic5 = bluetoothGattCharacteristic22;
                        enumC6418op = enumC6418op8;
                        bluetoothGattCharacteristic4 = bluetoothGattCharacteristic21;
                        c0894Ip4 = c0894Ip12;
                        bluetoothGattCharacteristic3 = bluetoothGattCharacteristic23;
                        bArr = (byte[]) obj;
                        if (bArr != null) {
                        }
                        break;
                    case 7:
                        int i16 = c0062Ap.a0;
                        i5 = c0062Ap.Z;
                        C5589lV0 c5589lV011 = (C5589lV0) c0062Ap.W;
                        bluetoothGattCharacteristic4 = (BluetoothGattCharacteristic) c0062Ap.V;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic24 = (BluetoothGattCharacteristic) c0062Ap.U;
                        bluetoothGattCharacteristic5 = (BluetoothGattCharacteristic) c0062Ap.T;
                        bluetoothGattCharacteristic3 = (BluetoothGattCharacteristic) c0062Ap.S;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic25 = (BluetoothGattCharacteristic) c0062Ap.R;
                        c0894Ip4 = c0062Ap.Q;
                        LX2.c(obj);
                        enumC6418op2 = enumC6418op5;
                        bluetoothGattCharacteristic8 = bluetoothGattCharacteristic24;
                        characteristic2 = bluetoothGattCharacteristic25;
                        enumC6418op = enumC6418op8;
                        c5589lV0 = c5589lV011;
                        i4 = i16;
                        enumC6418op3 = enumC6418op6;
                        bArr3 = (byte[]) obj;
                        if (bArr3 != null) {
                        }
                        break;
                    case 8:
                        int i17 = c0062Ap.a0;
                        i5 = c0062Ap.Z;
                        C6089nV0 c6089nV07 = c0062Ap.Y;
                        bArr2 = c0062Ap.X;
                        c5589lV02 = (C5589lV0) c0062Ap.W;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic26 = (BluetoothGattCharacteristic) c0062Ap.V;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic27 = (BluetoothGattCharacteristic) c0062Ap.U;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic28 = (BluetoothGattCharacteristic) c0062Ap.T;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic29 = (BluetoothGattCharacteristic) c0062Ap.S;
                        bluetoothGattCharacteristic9 = (BluetoothGattCharacteristic) c0062Ap.R;
                        c0894Ip4 = c0062Ap.Q;
                        LX2.c(obj);
                        enumC6418op2 = enumC6418op5;
                        bluetoothGattCharacteristic6 = bluetoothGattCharacteristic26;
                        bluetoothGattCharacteristic5 = bluetoothGattCharacteristic28;
                        c6089nV0 = c6089nV07;
                        i4 = i17;
                        enumC6418op3 = enumC6418op6;
                        bluetoothGattCharacteristic10 = bluetoothGattCharacteristic27;
                        bluetoothGattCharacteristic3 = bluetoothGattCharacteristic29;
                        enumC6418op = enumC6418op8;
                        c6089nV0.getClass();
                        d = C6089nV0.d((byte[]) obj);
                        if (d != null) {
                        }
                        break;
                    case 9:
                        int i18 = c0062Ap.b0;
                        int i19 = c0062Ap.a0;
                        i9 = c0062Ap.Z;
                        byte[] bArr16 = c0062Ap.X;
                        C5589lV0 c5589lV012 = (C5589lV0) c0062Ap.W;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic30 = (BluetoothGattCharacteristic) c0062Ap.V;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic31 = (BluetoothGattCharacteristic) c0062Ap.U;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic32 = (BluetoothGattCharacteristic) c0062Ap.T;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic33 = (BluetoothGattCharacteristic) c0062Ap.S;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic34 = (BluetoothGattCharacteristic) c0062Ap.R;
                        c0894Ip4 = c0062Ap.Q;
                        LX2.c(obj);
                        enumC6418op2 = enumC6418op5;
                        c5589lV03 = c5589lV012;
                        bluetoothGattCharacteristic12 = bluetoothGattCharacteristic30;
                        bluetoothGattCharacteristic5 = bluetoothGattCharacteristic32;
                        i6 = i19;
                        bArr4 = bArr16;
                        enumC6418op4 = enumC6418op10;
                        i8 = i18;
                        enumC6418op3 = enumC6418op6;
                        bluetoothGattCharacteristic10 = bluetoothGattCharacteristic31;
                        bluetoothGattCharacteristic3 = bluetoothGattCharacteristic33;
                        enumC6418op = enumC6418op8;
                        bluetoothGattCharacteristic11 = bluetoothGattCharacteristic34;
                        c6089nV02 = C6089nV0.a;
                        c0062Ap.Q = c0894Ip4;
                        c0062Ap.R = bluetoothGattCharacteristic11;
                        c0062Ap.S = bluetoothGattCharacteristic3;
                        c0062Ap.T = bluetoothGattCharacteristic5;
                        c0062Ap.U = bluetoothGattCharacteristic10;
                        c0062Ap.V = bluetoothGattCharacteristic12;
                        c0062Ap.W = c5589lV03;
                        c0062Ap.X = bArr4;
                        c0062Ap.Y = c6089nV02;
                        c0062Ap.Z = i9;
                        c0062Ap.a0 = i6;
                        c0062Ap.b0 = i8;
                        c0062Ap.e0 = 10;
                        h2 = c0894Ip4.h(bluetoothGattCharacteristic5, c0062Ap);
                        if (h2 != enumC7579tT) {
                        }
                        break;
                    case 10:
                        int i20 = c0062Ap.b0;
                        int i21 = c0062Ap.a0;
                        int i22 = c0062Ap.Z;
                        c6089nV02 = c0062Ap.Y;
                        bArr4 = c0062Ap.X;
                        c5589lV05 = (C5589lV0) c0062Ap.W;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic35 = (BluetoothGattCharacteristic) c0062Ap.V;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic36 = (BluetoothGattCharacteristic) c0062Ap.U;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic37 = (BluetoothGattCharacteristic) c0062Ap.T;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic38 = (BluetoothGattCharacteristic) c0062Ap.S;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic39 = (BluetoothGattCharacteristic) c0062Ap.R;
                        C0894Ip c0894Ip13 = c0062Ap.Q;
                        LX2.c(obj);
                        enumC6418op2 = enumC6418op5;
                        bluetoothGattCharacteristic6 = bluetoothGattCharacteristic35;
                        bluetoothGattCharacteristic3 = bluetoothGattCharacteristic38;
                        i6 = i21;
                        c0894Ip6 = c0894Ip13;
                        i11 = i20;
                        enumC6418op4 = enumC6418op10;
                        bluetoothGattCharacteristic14 = bluetoothGattCharacteristic37;
                        enumC6418op = enumC6418op8;
                        bluetoothGattCharacteristic11 = bluetoothGattCharacteristic39;
                        c0062Ap2 = c0062Ap;
                        i7 = i22;
                        enumC6418op3 = enumC6418op6;
                        bluetoothGattCharacteristic10 = bluetoothGattCharacteristic36;
                        c6089nV02.getClass();
                        d = C6089nV0.d((byte[]) obj);
                        if (d != null) {
                        }
                        break;
                    case 11:
                        int i23 = c0062Ap.a0;
                        i5 = c0062Ap.Z;
                        bArr5 = (byte[]) c0062Ap.W;
                        c5589lV04 = (C5589lV0) c0062Ap.V;
                        bluetoothGattCharacteristic13 = (BluetoothGattCharacteristic) c0062Ap.U;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic40 = (BluetoothGattCharacteristic) c0062Ap.T;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic41 = (BluetoothGattCharacteristic) c0062Ap.S;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic42 = (BluetoothGattCharacteristic) c0062Ap.R;
                        C0894Ip c0894Ip14 = c0062Ap.Q;
                        LX2.c(obj);
                        c0894Ip5 = c0894Ip14;
                        enumC6418op2 = enumC6418op5;
                        enumC6418op3 = enumC6418op6;
                        enumC6418op = enumC6418op8;
                        bluetoothGattCharacteristic10 = bluetoothGattCharacteristic40;
                        bluetoothGattCharacteristic5 = bluetoothGattCharacteristic41;
                        i10 = i23;
                        bluetoothGattCharacteristic3 = bluetoothGattCharacteristic42;
                        enumC6418op4 = enumC6418op10;
                        bArr6 = (byte[]) obj;
                        if (bArr6 != null) {
                        }
                        break;
                    case 12:
                        int i24 = c0062Ap.Z;
                        byte[] bArr17 = (byte[]) c0062Ap.W;
                        byte[] bArr18 = (byte[]) c0062Ap.V;
                        C5589lV0 c5589lV013 = (C5589lV0) c0062Ap.U;
                        bluetoothGattCharacteristic15 = (BluetoothGattCharacteristic) c0062Ap.T;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic43 = (BluetoothGattCharacteristic) c0062Ap.S;
                        bluetoothGattCharacteristic5 = (BluetoothGattCharacteristic) c0062Ap.R;
                        C0894Ip c0894Ip15 = c0062Ap.Q;
                        LX2.c(obj);
                        bArr9 = bArr17;
                        enumC6418op2 = enumC6418op5;
                        enumC6418op3 = enumC6418op6;
                        enumC6418op = enumC6418op8;
                        enumC6418op4 = enumC6418op10;
                        bluetoothGattCharacteristic16 = bluetoothGattCharacteristic43;
                        z2 = false;
                        bArr8 = bArr18;
                        i12 = i24;
                        c0894Ip7 = c0894Ip15;
                        c5589lV06 = c5589lV013;
                        if (((Boolean) obj).booleanValue()) {
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        i12 = c0062Ap.Z;
                        c6089nV03 = (C6089nV0) c0062Ap.W;
                        byte[] bArr19 = (byte[]) c0062Ap.V;
                        bArr10 = (byte[]) c0062Ap.U;
                        c5589lV06 = (C5589lV0) c0062Ap.T;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic44 = (BluetoothGattCharacteristic) c0062Ap.S;
                        bluetoothGattCharacteristic16 = (BluetoothGattCharacteristic) c0062Ap.R;
                        c0894Ip7 = c0062Ap.Q;
                        LX2.c(obj);
                        enumC6418op2 = enumC6418op5;
                        enumC6418op3 = enumC6418op6;
                        enumC6418op = enumC6418op8;
                        bArr9 = bArr19;
                        enumC6418op4 = enumC6418op10;
                        bluetoothGattCharacteristic15 = bluetoothGattCharacteristic44;
                        z3 = false;
                        c6089nV03.getClass();
                        d2 = C6089nV0.d((byte[]) obj);
                        if (d2 != null) {
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        C5839mV0 c5839mV02 = (C5839mV0) c0062Ap.V;
                        byte[] bArr20 = (byte[]) c0062Ap.U;
                        byte[] bArr21 = (byte[]) c0062Ap.T;
                        C5589lV0 c5589lV014 = (C5589lV0) c0062Ap.S;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic45 = (BluetoothGattCharacteristic) c0062Ap.R;
                        C0894Ip c0894Ip16 = c0062Ap.Q;
                        LX2.c(obj);
                        bArr9 = bArr20;
                        enumC6418op = enumC6418op8;
                        bluetoothGattCharacteristic17 = bluetoothGattCharacteristic45;
                        enumC6418op4 = enumC6418op10;
                        z4 = false;
                        c5589lV07 = c5589lV014;
                        c5839mV0 = c5839mV02;
                        bArr11 = bArr21;
                        c0894Ip8 = c0894Ip16;
                        bArr12 = (byte[]) obj;
                        if (bArr12 != null) {
                        }
                        break;
                    case 15:
                        bArr13 = (byte[]) c0062Ap.W;
                        bArr11 = (byte[]) c0062Ap.V;
                        c6089nV04 = (C6089nV0) c0062Ap.U;
                        c0894Ip8 = (C0894Ip) c0062Ap.T;
                        c5839mV0 = (C5839mV0) c0062Ap.S;
                        c5589lV07 = (C5589lV0) c0062Ap.R;
                        c0894Ip9 = c0062Ap.Q;
                        LX2.c(obj);
                        enumC6418op = enumC6418op8;
                        enumC6418op4 = enumC6418op10;
                        z5 = false;
                        bArr14 = (byte[]) obj;
                        if (bArr14 != null) {
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c0062Ap = new C0062Ap(this, cs);
        Object obj3 = c0062Ap.c0;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0062Ap.e0;
        EnumC6418op enumC6418op52 = EnumC6418op.T;
        EnumC6418op enumC6418op62 = EnumC6418op.S;
        EnumC6418op enumC6418op72 = EnumC6418op.O;
        EnumC6418op enumC6418op82 = EnumC6418op.Q;
        EnumC6418op enumC6418op92 = EnumC6418op.Z;
        EnumC6418op enumC6418op102 = EnumC6418op.R;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r9v1, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable h(BluetoothGattCharacteristic bluetoothGattCharacteristic, CS cs) {
        C0374Dp c0374Dp;
        int i;
        boolean z;
        C5418kp c5418kp;
        if (cs instanceof C0374Dp) {
            c0374Dp = (C0374Dp) cs;
            int i2 = c0374Dp.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0374Dp.S = i2 - Integer.MIN_VALUE;
                Object obj = c0374Dp.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0374Dp.S;
                if (i != 0) {
                    LX2.c(obj);
                    BluetoothGatt bluetoothGatt = this.d;
                    if (bluetoothGatt == null) {
                        return null;
                    }
                    e();
                    if (this.e) {
                        return null;
                    }
                    try {
                        z = bluetoothGatt.readCharacteristic(bluetoothGattCharacteristic);
                    } catch (SecurityException unused) {
                        z = false;
                    }
                    if (!z) {
                        return null;
                    }
                    if (this.e) {
                        obj = null;
                    } else {
                        C0270Cp c0270Cp = new C0270Cp(this, null, bluetoothGattCharacteristic);
                        c0374Dp.S = 1;
                        obj = AbstractC6067nP2.e(3000L, c0270Cp, c0374Dp);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c5418kp = (C5418kp) obj;
                if (c5418kp != null) {
                    return null;
                }
                ?? r9 = c5418kp.b;
                if (c5418kp.c == 0) {
                    return r9;
                }
                return null;
            }
        }
        c0374Dp = new C0374Dp(this, cs);
        Object obj2 = c0374Dp.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0374Dp.S;
        if (i != 0) {
        }
        c5418kp = (C5418kp) obj2;
        if (c5418kp != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(CS cs) {
        C0478Ep c0478Ep;
        int i;
        C0894Ip c0894Ip;
        C6089nV0 c6089nV0;
        C5839mV0 d;
        if (cs instanceof C0478Ep) {
            c0478Ep = (C0478Ep) cs;
            int i2 = c0478Ep.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0478Ep.U = i2 - Integer.MIN_VALUE;
                Object obj = c0478Ep.S;
                Object obj2 = EnumC7579tT.N;
                i = c0478Ep.U;
                if (i != 0) {
                    LX2.c(obj);
                    BluetoothGattCharacteristic bluetoothGattCharacteristic = this.n;
                    if (bluetoothGattCharacteristic == null || !this.i) {
                        return null;
                    }
                    C6089nV0 c6089nV02 = C6089nV0.a;
                    c0478Ep.Q = this;
                    c0478Ep.R = c6089nV02;
                    c0478Ep.U = 1;
                    obj = h(bluetoothGattCharacteristic, c0478Ep);
                    if (obj == obj2) {
                        return obj2;
                    }
                    c0894Ip = this;
                    c6089nV0 = c6089nV02;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6089nV0 = c0478Ep.R;
                    c0894Ip = c0478Ep.Q;
                    LX2.c(obj);
                }
                c6089nV0.getClass();
                d = C6089nV0.d((byte[]) obj);
                if (d != null) {
                    return null;
                }
                c0894Ip.j = d;
                return d;
            }
        }
        c0478Ep = new C0478Ep(this, cs);
        Object obj3 = c0478Ep.S;
        Object obj22 = EnumC7579tT.N;
        i = c0478Ep.U;
        if (i != 0) {
        }
        c6089nV0.getClass();
        d = C6089nV0.d((byte[]) obj3);
        if (d != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x005f, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, CS cs) {
        C0790Hp c0790Hp;
        int i;
        boolean z;
        int writeCharacteristic;
        C5918mp c5918mp;
        if (cs instanceof C0790Hp) {
            c0790Hp = (C0790Hp) cs;
            int i2 = c0790Hp.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0790Hp.S = i2 - Integer.MIN_VALUE;
                Object obj = c0790Hp.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0790Hp.S;
                if (i != 0) {
                    LX2.c(obj);
                    BluetoothGatt bluetoothGatt = this.d;
                    if (bluetoothGatt == null) {
                        return Boolean.FALSE;
                    }
                    e();
                    if (this.e) {
                        return Boolean.FALSE;
                    }
                    try {
                    } catch (SecurityException unused) {
                        z = false;
                    }
                    if (Build.VERSION.SDK_INT >= 33) {
                        writeCharacteristic = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic, bArr, 2);
                        if (writeCharacteristic == 0) {
                            z = true;
                        }
                        z = false;
                    } else {
                        bluetoothGattCharacteristic.setWriteType(2);
                        bluetoothGattCharacteristic.setValue(bArr);
                        z = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
                    }
                    if (!z) {
                        return Boolean.FALSE;
                    }
                    obj = null;
                    if (!this.e) {
                        C0686Gp c0686Gp = new C0686Gp(this, null, bluetoothGattCharacteristic);
                        c0790Hp.S = 1;
                        obj = AbstractC6067nP2.e(3000L, c0686Gp, c0790Hp);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c5918mp = (C5918mp) obj;
                if (c5918mp != null) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(c5918mp.b == 0);
            }
        }
        c0790Hp = new C0790Hp(this, cs);
        Object obj2 = c0790Hp.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0790Hp.S;
        if (i != 0) {
        }
        c5918mp = (C5918mp) obj2;
        if (c5918mp != null) {
        }
    }
}
