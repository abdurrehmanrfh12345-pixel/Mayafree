package defpackage;

import java.io.IOException;

/* renamed from: to, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7663to extends IM2 implements NN2 {
    private static final C7663to zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private VM2 zze = C4060fO2.Q;
    private String zzg = "";
    private JL2 zzh = JL2.O;

    static {
        C7663to c7663to = new C7663to();
        zzb = c7663to;
        IM2.h(C7663to.class, c7663to);
    }

    public static C7663to n(byte[] bArr, C4303gM2 c4303gM2) {
        IM2 im2 = zzb;
        int length = bArr.length;
        if (length != 0) {
            im2 = (IM2) im2.m(4, null);
            try {
                FO2 a = C3809eO2.c.a(im2.getClass());
                a.f(im2, bArr, 0, length, new C7050rL2(c4303gM2));
                a.a(im2);
            } catch (C3054bN2 e) {
                throw e;
            } catch (C5066jP2 e2) {
                throw new IOException(e2.getMessage());
            } catch (IOException e3) {
                if (e3.getCause() instanceof C3054bN2) {
                    throw ((C3054bN2) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        }
        if (im2 == null || IM2.j(im2, true)) {
            return (C7663to) im2;
        }
        throw new IOException(new C5066jP2().getMessage());
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", FK2.class, "zzf", C8538xI2.c, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new C7663to();
        }
        if (i2 == 4) {
            return new C3328cT2(14, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final VM2 o() {
        return this.zze;
    }
}
