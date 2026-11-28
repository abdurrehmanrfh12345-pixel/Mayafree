package defpackage;

import android.view.MotionEvent;
import java.util.List;

/* loaded from: classes.dex */
public final class HA1 {
    public final List a;
    public final C4862ib b;
    public final int c;
    public int d;

    public HA1(List list, C4862ib c4862ib) {
        this.a = list;
        this.b = c4862ib;
        MotionEvent motionEvent = c4862ib != null ? (MotionEvent) ((C4275gF2) c4862ib.Q).P : null;
        int i = 0;
        this.c = motionEvent != null ? motionEvent.getButtonState() : 0;
        MotionEvent motionEvent2 = c4862ib != null ? (MotionEvent) ((C4275gF2) c4862ib.Q).P : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = c4862ib != null ? (MotionEvent) ((C4275gF2) c4862ib.Q).P : null;
        int i2 = 1;
        if (motionEvent3 == null) {
            int size = list.size();
            while (true) {
                if (i >= size) {
                    i2 = 3;
                    break;
                }
                OA1 oa1 = (OA1) list.get(i);
                if (AbstractC2827aT2.c(oa1)) {
                    i2 = 2;
                    break;
                } else if (AbstractC2827aT2.a(oa1)) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 8:
                                i = 6;
                                break;
                            case 9:
                                i = 4;
                                break;
                            case 10:
                                i = 5;
                                break;
                        }
                        i2 = i;
                    }
                    i = 3;
                    i2 = i;
                }
                i = 2;
                i2 = i;
            }
            i = 1;
            i2 = i;
        }
        this.d = i2;
    }
}
