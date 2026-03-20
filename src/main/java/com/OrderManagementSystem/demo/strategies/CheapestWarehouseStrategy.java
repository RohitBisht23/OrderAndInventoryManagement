package com.OrderManagementSystem.demo.strategies;

import com.OrderManagementSystem.demo.entities.Warehouse;

import java.util.List;

public class CheapestWarehouseStrategy extends WarehouseSelectionStrategies{

    @Override
    public Warehouse selectWarehouse(List<Warehouse> warehouseList) {
        return warehouseList.get(0);
    }

}
