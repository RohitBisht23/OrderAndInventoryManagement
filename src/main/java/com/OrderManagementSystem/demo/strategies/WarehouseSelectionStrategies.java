package com.OrderManagementSystem.demo.strategies;

import com.OrderManagementSystem.demo.entities.Warehouse;

import java.util.List;

public abstract class WarehouseSelectionStrategies {

    public abstract Warehouse selectWarehouse(List<Warehouse> warehouseList);

}
