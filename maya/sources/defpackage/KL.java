package defpackage;

import android.graphics.Rect;
import android.media.MediaCodec;
import android.util.Size;
import java.util.Comparator;

/* loaded from: classes2.dex */
public final /* synthetic */ class KL implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ KL(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                for (InterfaceC0543Ff0 interfaceC0543Ff0 : (InterfaceC0543Ff0[]) this.b) {
                    int b = AbstractC6467p03.b((Comparable) interfaceC0543Ff0.l(obj), (Comparable) interfaceC0543Ff0.l(obj2));
                    if (b != 0) {
                        return b;
                    }
                }
                return 0;
            case 1:
                return ((Number) ((InterfaceC0959Jf0) this.b).j(obj, obj2)).intValue();
            case 2:
                C0774Hl c0774Hl = (C0774Hl) obj2;
                ((C8655xm) this.b).getClass();
                Class cls = ((C0774Hl) obj).a.j;
                int i = 1;
                int i2 = cls == MediaCodec.class ? 2 : cls == ZB1.class ? 0 : 1;
                Class cls2 = c0774Hl.a.j;
                if (cls2 == MediaCodec.class) {
                    i = 2;
                } else if (cls2 == ZB1.class) {
                    i = 0;
                }
                return i2 - i;
            default:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                int width = size.getWidth();
                Rect rect = (Rect) this.b;
                return (Math.abs(size.getHeight() - rect.height()) + Math.abs(width - rect.width())) - (Math.abs(size2.getHeight() - rect.height()) + Math.abs(size2.getWidth() - rect.width()));
        }
    }
}
