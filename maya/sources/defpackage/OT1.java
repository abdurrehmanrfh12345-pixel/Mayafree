package defpackage;

import android.net.Uri;
import com.getmaya.android.relay.SendToPcActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;

/* loaded from: classes.dex */
public final class OT1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ SendToPcActivity R;
    public final /* synthetic */ C1631Pr1 S;
    public final /* synthetic */ Uri T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OT1(SendToPcActivity sendToPcActivity, C1631Pr1 c1631Pr1, Uri uri, CS cs) {
        super(2, cs);
        this.R = sendToPcActivity;
        this.S = c1631Pr1;
        this.T = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OT1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OT1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        C3673dr1 k;
        LX2.c(obj);
        C1631Pr1 c1631Pr1 = this.S;
        Uri uri = this.T;
        int i = SendToPcActivity.N;
        SendToPcActivity sendToPcActivity = this.R;
        sendToPcActivity.getClass();
        try {
            k = c1631Pr1.k(uri);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (k == null) {
            return null;
        }
        File file = new File(c1631Pr1.f, AbstractC1564Pa2.p0(12, AbstractC2396Xa2.s(UUID.randomUUID().toString(), "-", "", false)));
        file.mkdirs();
        File file2 = new File(file, C3841eW2.I(k.b));
        InputStream openInputStream = sendToPcActivity.getContentResolver().openInputStream(uri);
        if (openInputStream == null) {
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                TX2.d(openInputStream, fileOutputStream);
                PZ2.s(fileOutputStream, null);
                PZ2.s(openInputStream, null);
                if (file2.length() > 0) {
                    rk1 = new C3673dr1(Uri.fromFile(file2).toString(), file2.length(), k.b, k.c);
                    return (C3673dr1) (rk1 instanceof RK1 ? null : rk1);
                }
                file2.delete();
                file.delete();
                return null;
            } finally {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                PZ2.s(openInputStream, th2);
                throw th3;
            }
        }
    }
}
