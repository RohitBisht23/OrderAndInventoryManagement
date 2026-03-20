package com.OrderManagementSystem.demo.entities;

import com.OrderManagementSystem.demo.strategies.WarehouseSelectionStrategies;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Setter
@Getter
public class WarehouseController {
    List<Warehouse> warehouseList;
    WarehouseSelectionStrategies strategies;

    public WarehouseController(List<Warehouse> warehouseList, WarehouseSelectionStrategies strategies) {
        this.warehouseList = warehouseList;
        this.strategies = strategies;
    }

    public void addNewWarehouse(Warehouse warehouse) {
        warehouseList.add(warehouse);
    }

    public void removeFromWarehouse(Warehouse warehouse) {
        warehouseList.remove(warehouse);
    }

    public Warehouse selectWarehouse(WarehouseSelectionStrategies strategies) {
        this.strategies = strategies;
        return strategies.selectWarehouse(warehouseList);
    }
}
