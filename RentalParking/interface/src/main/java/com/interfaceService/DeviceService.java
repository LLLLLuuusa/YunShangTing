package com.interfaceService;

import com.domain.pojo.Device;

public interface DeviceService {
    Device open(String idName, String licenseNumber);

}
