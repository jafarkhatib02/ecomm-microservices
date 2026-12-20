create table if not exists category
(
    id          integer not null
    primary key,
    description varchar(255),
    name        varchar(255)
);

CREATE TABLE IF NOT EXISTS product
(
    id                 integer NOT NULL PRIMARY KEY,
    available_quantity integer NOT NULL,
    description        varchar(255),
    name               varchar(255),
    price              numeric(38, 2),
    category_id        integer,
    CONSTRAINT fk1mtsbur82frn64de7balymq9s
    FOREIGN KEY (category_id)
    REFERENCES category(id)
);

create sequence if not exists category_seq increment by 50;
create sequence if not exists product_seq increment by 50;