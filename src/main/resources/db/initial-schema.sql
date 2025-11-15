CREATE TABLE Proveedores (
    proveedor_id INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    telefono VARCHAR(20)
);

CREATE TABLE Productos (
    SKU VARCHAR(50) PRIMARY KEY,
    descripcion VARCHAR(255),
    cantidad INT NOT NULL DEFAULT 0,
    precio DECIMAL(10, 2) NOT NULL
);

CREATE TABLE Movimientos (
    movimiento_id INT PRIMARY KEY,
    sku VARCHAR(50) NOT NULL,
    proveedor_id INT NOT NULL,
    fecha_compra DATE NULL,
    fecha_venta DATE NULL,
    
    CONSTRAINT fk_producto_sku
        FOREIGN KEY (sku) 
        REFERENCES Productos(SKU),
        
    CONSTRAINT fk_proveedor_id
        FOREIGN KEY (proveedor_id) 
        REFERENCES Proveedores(proveedor_id)
);