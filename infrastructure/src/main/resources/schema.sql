-- TELÉFONO
CREATE TABLE phone (
    id VARCHAR(50) PRIMARY KEY,
    brand VARCHAR(100) NOT NULL,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(1000),
    base_price DECIMAL(10,2) NOT NULL,
    rating DECIMAL(3,1),
    image_url VARCHAR(500)
);

-- ESPECIFICACIONES
CREATE TABLE specs (
    phone_id VARCHAR(50) PRIMARY KEY,
    screen VARCHAR(100),
    resolution VARCHAR(100),
    processor VARCHAR(100),
    main_camera VARCHAR(200),
    selfie_camera VARCHAR(100),
    battery VARCHAR(100),
    os VARCHAR(100),
    screen_refresh_rate VARCHAR(100),
    CONSTRAINT fk_specs_phone FOREIGN KEY (phone_id) REFERENCES phone (id)
);

-- COLORES
CREATE TABLE color_option (
    id INT AUTO_INCREMENT PRIMARY KEY,
    phone_id VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    hex_code VARCHAR(7) NOT NULL,
    image_url VARCHAR(500),
    CONSTRAINT fk_color_phone FOREIGN KEY (phone_id) REFERENCES phone (id)
);

-- VARIACIONES DEL ALMACENAMIENTO
CREATE TABLE storage_option (
    id INT AUTO_INCREMENT PRIMARY KEY,
    phone_id VARCHAR(50) NOT NULL,
    capacity VARCHAR(20) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_storage_phone FOREIGN KEY (phone_id) REFERENCES phone (id)
);

CREATE TABLE brand (
   acronym VARCHAR(3) PRIMARY KEY,
   name VARCHAR(50) NOT NULL UNIQUE,
   active BOOLEAN NOT NULL DEFAULT TRUE
);