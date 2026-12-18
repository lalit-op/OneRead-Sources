package com.my.target.common;

/* JADX INFO: loaded from: classes2.dex */
public final class MyTargetConfig {
    public final boolean isTrackingEnvironmentEnabled;
    public final boolean isTrackingLocationEnabled;
    public final String[] testDevices;

    public static final class Builder {
        private static final boolean DEFAULT_TRACKING_ENVIRONMENT = true;
        private static final boolean DEFAULT_TRACKING_LOCATION = false;
        public String[] testDevices;
        public boolean trackingEnvironment = true;
        public boolean trackingLocation = false;

        public MyTargetConfig build() {
            return new MyTargetConfig(this.trackingEnvironment, this.trackingLocation, this.testDevices);
        }

        public Builder from(MyTargetConfig myTargetConfig) {
            this.trackingLocation = myTargetConfig.isTrackingLocationEnabled;
            this.trackingEnvironment = myTargetConfig.isTrackingEnvironmentEnabled;
            this.testDevices = myTargetConfig.testDevices;
            return this;
        }

        public Builder withTestDevices(String... strArr) {
            this.testDevices = strArr;
            return this;
        }

        public Builder withTrackingEnvironment(boolean z10) {
            this.trackingEnvironment = z10;
            return this;
        }

        public Builder withTrackingLocation(boolean z10) {
            this.trackingLocation = z10;
            return this;
        }
    }

    public MyTargetConfig(boolean z10, boolean z11, String[] strArr) {
        this.isTrackingEnvironmentEnabled = z10;
        this.isTrackingLocationEnabled = z11;
        this.testDevices = strArr;
    }
}
