DROP TABLE IF EXISTS Ascensiones ;
DROP TABLE IF EXISTS Picos ;
DROP TABLE IF EXISTS Alpinistas ;


-- Se crean las tablas, primero las que no tienen claves foraneas

CREATE TABLE Picos (
    idPico INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    cordillera VARCHAR(100) NOT NULL,
    localizacion VARCHAR(100),
    altitud INT NOT NULL
);


CREATE TABLE Alpinistas (
    idAlpinista INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    nacionalidad VARCHAR(50),
    fecha_nacimiento DATE
);

-- Se crea la ultima ya que tiene claves foraneas a las dos anteriores
CREATE TABLE Ascensiones (
    idAscension INT AUTO_INCREMENT PRIMARY KEY,
    
    idPico INT NOT NULL,
    idAlpinista INT NOT NULL,
    
    fecha DATE,
    intento INT,
    via VARCHAR(100),

    CONSTRAINT fk_asc_pico
        FOREIGN KEY (idPico)
        REFERENCES Picos(idPico)
        ON UPDATE CASCADE
        ON DELETE CASCADE,

    CONSTRAINT fk_asc_alpinista
        FOREIGN KEY (idAlpinista)
        REFERENCES Alpinistas(idAlpinista)
        ON UPDATE CASCADE
        ON DELETE CASCADE
);
