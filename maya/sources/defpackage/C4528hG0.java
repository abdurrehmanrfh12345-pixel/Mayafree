package defpackage;

import android.service.notification.StatusBarNotification;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Comparator;

/* renamed from: hG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4528hG0 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ C4528hG0(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long timestamp;
        long timestamp2;
        switch (this.a) {
            case 0:
                return AbstractC6467p03.b(Long.valueOf(((VF0) obj).a), Long.valueOf(((VF0) obj2).a));
            case 1:
                return AbstractC6467p03.b(Long.valueOf(((VF0) obj).a), Long.valueOf(((VF0) obj2).a));
            case 2:
                return AbstractC6467p03.b(Long.valueOf(((VF0) obj2).a), Long.valueOf(((VF0) obj).a));
            case 3:
                return AbstractC6467p03.b(Integer.valueOf(((YF0) ((C1727Qp1) obj2).O).a), Integer.valueOf(((YF0) ((C1727Qp1) obj).O).a));
            case 4:
                return AbstractC6467p03.b(Integer.valueOf(((YF0) ((C1727Qp1) obj2).O).a), Integer.valueOf(((YF0) ((C1727Qp1) obj).O).a));
            case 5:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 6:
                return AbstractC6467p03.b(Float.valueOf(((GM0) obj).e), Float.valueOf(((GM0) obj2).e));
            case 7:
                return AbstractC6467p03.b(Integer.valueOf(((OL1) obj).a), Integer.valueOf(((OL1) obj2).a));
            case 8:
                return AbstractC6467p03.b((Comparable) ((C1727Qp1) obj).O, (Comparable) ((C1727Qp1) obj2).O);
            case 9:
                Long l = ((C7013rC1) obj2).h;
                Long valueOf = Long.valueOf(l != null ? l.longValue() : 0L);
                Long l2 = ((C7013rC1) obj).h;
                return AbstractC6467p03.b(valueOf, Long.valueOf(l2 != null ? l2.longValue() : 0L));
            case 10:
                return AbstractC6467p03.b(Long.valueOf(((C7571tR) obj2).q), Long.valueOf(((C7571tR) obj).q));
            case 11:
                return AbstractC6467p03.b(Integer.valueOf(((C8720y12) obj).b), Integer.valueOf(((C8720y12) obj2).b));
            case 12:
                return AbstractC6467p03.b(Long.valueOf(((StatusBarNotification) obj).getPostTime()), Long.valueOf(((StatusBarNotification) obj2).getPostTime()));
            case TYPE_UINT32_VALUE:
                return AbstractC6467p03.b(Integer.valueOf(((E51) obj).a), Integer.valueOf(((E51) obj2).a));
            case TYPE_ENUM_VALUE:
                return AbstractC6467p03.b((Comparable) ((C1727Qp1) obj2).O, (Comparable) ((C1727Qp1) obj).O);
            case 15:
                return AbstractC6467p03.b(Long.valueOf(((C4242g71) obj2).e), Long.valueOf(((C4242g71) obj).e));
            case 16:
                return AbstractC6467p03.b((Long) ((C7420sp2) obj2).N, (Long) ((C7420sp2) obj).N);
            case TYPE_SINT32_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((O71) obj).d), Long.valueOf(((O71) obj2).d));
            case TYPE_SINT64_VALUE:
                return AbstractC6467p03.b(Long.valueOf(((O71) obj2).d), Long.valueOf(((O71) obj).d));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return AbstractC6467p03.b(Double.valueOf(((C2742a81) obj2).c), Double.valueOf(((C2742a81) obj).c));
            case 20:
                return AbstractC6467p03.b(Long.valueOf(((C6252o91) obj).d), Long.valueOf(((C6252o91) obj2).d));
            case 21:
                return AbstractC6467p03.b(Integer.valueOf(((C0844Ic1) obj2).e), Integer.valueOf(((C0844Ic1) obj).e));
            case 22:
                return AbstractC6467p03.b(Integer.valueOf(((C3105ba1) obj2).b), Integer.valueOf(((C3105ba1) obj).b));
            case 23:
                return AbstractC6467p03.b(Integer.valueOf(((C3105ba1) obj2).b), Integer.valueOf(((C3105ba1) obj).b));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                timestamp = AbstractC4209g.d(obj2).getTimestamp();
                Long valueOf2 = Long.valueOf(timestamp);
                timestamp2 = AbstractC4209g.d(obj).getTimestamp();
                return AbstractC6467p03.b(valueOf2, Long.valueOf(timestamp2));
            case 25:
                return AbstractC6467p03.b((Integer) ((C7420sp2) obj).N, (Integer) ((C7420sp2) obj2).N);
            case 26:
                return AbstractC6467p03.b((Integer) ((C1727Qp1) obj).N, (Integer) ((C1727Qp1) obj2).N);
            case 27:
                return AbstractC6467p03.b(Long.valueOf(((C5137jh1) obj2).i), Long.valueOf(((C5137jh1) obj).i));
            case 28:
                return AbstractC6467p03.b(Long.valueOf(((C5137jh1) obj2).i), Long.valueOf(((C5137jh1) obj).i));
            default:
                return AbstractC6467p03.b(Long.valueOf(((SC0) obj2).a), Long.valueOf(((SC0) obj).a));
        }
    }
}
