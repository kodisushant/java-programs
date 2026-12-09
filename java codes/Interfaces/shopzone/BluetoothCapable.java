interface BluetoothCapable {
    void connectToBluetoothDevice(String deviceName);
    void disconnectFromBluetoothDevice();
    boolean isBluetoothConnected();
}