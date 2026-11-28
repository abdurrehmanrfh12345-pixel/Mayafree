package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* renamed from: w30, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8226w30 extends HO2 {
    public final TextView b;
    public final C6727q30 c;
    public boolean d = true;

    public C8226w30(TextView textView) {
        this.b = textView;
        this.c = new C6727q30(textView);
    }

    @Override // defpackage.HO2
    public final InputFilter[] d(InputFilter[] inputFilterArr) {
        if (!this.d) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof C6727q30) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            C6727q30 c6727q30 = this.c;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c6727q30;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == c6727q30) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // defpackage.HO2
    public final void j(boolean z) {
        if (z) {
            m();
        }
    }

    @Override // defpackage.HO2
    public final void k(boolean z) {
        this.d = z;
        m();
        TextView textView = this.b;
        textView.setFilters(d(textView.getFilters()));
    }

    public final void m() {
        TextView textView = this.b;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.d) {
            if (!(transformationMethod instanceof A30) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new A30(transformationMethod);
            }
        } else if (transformationMethod instanceof A30) {
            transformationMethod = ((A30) transformationMethod).a;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
