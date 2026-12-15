package com.dishii.soh;

import org.junit.Test;
import static org.junit.Assert.*;

public class BundledAssetsVersionTest {
    @Test public void firstInstallNeedsBundledAssets() {
        assertTrue(AssetCopyUtil.needsBundledAssetRefresh(903002001, 0, false));
    }
    @Test public void upgradeRefreshesExistingAssets() {
        assertTrue(AssetCopyUtil.needsBundledAssetRefresh(903002001, 903001001, true));
    }
    @Test public void unchangedVerifiedBundleDoesNotNeedRefresh() {
        assertFalse(AssetCopyUtil.needsBundledAssetRefresh(903002001, 903002001, true));
    }
    @Test public void missingTorchConfigurationForcesRepair() {
        assertTrue(AssetCopyUtil.needsBundledAssetRefresh(903002001, 903002001, false));
    }
}
