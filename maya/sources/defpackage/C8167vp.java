package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import java.util.UUID;

/* renamed from: vp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8167vp extends BluetoothGattCallback {
    public final /* synthetic */ C0894Ip a;
    public final /* synthetic */ C1621Pp b;

    public C8167vp(C0894Ip c0894Ip, C1621Pp c1621Pp) {
        this.a = c0894Ip;
        this.b = c1621Pp;
    }

    public final boolean a(BluetoothGatt bluetoothGatt) {
        BluetoothGatt bluetoothGatt2 = this.a.d;
        return bluetoothGatt2 == null || bluetoothGatt2 == bluetoothGatt;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (Build.VERSION.SDK_INT >= 33 || !a(bluetoothGatt)) {
            return;
        }
        C0894Ip.a(this.a, bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue());
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (Build.VERSION.SDK_INT >= 33 || !a(bluetoothGatt)) {
            return;
        }
        C4181ft c4181ft = this.a.c;
        UUID uuid = bluetoothGattCharacteristic.getUuid();
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        c4181ft.o(new C5418kp(uuid, value, i));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.o(new C5918mp(bluetoothGattCharacteristic.getUuid(), i));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (a(bluetoothGatt)) {
            boolean z = i2 == 2 && i == 0;
            if (!z) {
                this.a.e = true;
            }
            this.a.c.o(new C4917ip(z));
            if (z || !this.a.i) {
                return;
            }
            KX2.d(this.b.d, null, 0, new C7917up(this.a, null), 3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.o(new Object());
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.o(new C5668lp(i));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (a(bluetoothGatt)) {
            C0894Ip.a(this.a, bluetoothGattCharacteristic.getUuid(), bArr);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.o(new C5418kp(bluetoothGattCharacteristic.getUuid(), bArr, i));
        }
    }
}
