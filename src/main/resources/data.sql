insert into VENUE (VENUE_NAME, LINK_MORE_INFO, CAPACITY,
                   FOOD_PROVIDED, INDOOR, OUTDOOR, FREE_PARKING_AVAILABLE,
                   CITY, DISTANCE_FROM_PUBLIC_TRANSPORT_IN_KM,
                   IMAGE_URL)
values ('De Club', 'https://transitm.mechelen.be/de-club',
        150, false, true, false, true, 'Mechelen', 2,
        '/img/venue_club.jpg');


INSERT INTO VENUE
(VENUE_NAME, LINK_MORE_INFO, CAPACITY, FOOD_PROVIDED, INDOOR, OUTDOOR, FREE_PARKING_AVAILABLE, CITY, DISTANCE_FROM_PUBLIC_TRANSPORT_IN_KM, IMAGE_URL)
VALUES
    ('De Loods', 'https://example.com/deloods', 1000, TRUE, TRUE, TRUE, FALSE, 'Mechelen', 2, '/img/venue_deloods.jpg');

INSERT INTO VENUE
(VENUE_NAME, LINK_MORE_INFO, CAPACITY, FOOD_PROVIDED, INDOOR, OUTDOOR, FREE_PARKING_AVAILABLE, CITY, DISTANCE_FROM_PUBLIC_TRANSPORT_IN_KM, IMAGE_URL)
VALUES
    ('De Kuub', 'https://example.com/dekuub', 150, FALSE, TRUE, FALSE, TRUE, 'Mechelen', 1, '/img/venue_dekuub.jpg');


INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('Happy Paws Vet', 'Antwerp', 'VET', 'Meir 10', '03-111-111', 'MID', true);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('Gent Groom Studio', 'Gent', 'GROOMING', 'Korenmarkt 5', '09-222-222', 'LOW', false);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('Brussels PetShop', 'Brussels', 'PETSHOP', 'Rue Neuve 20', '02-333-333', 'MID', false);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('Puppy School Antwerp', 'Antwerp', 'TRAINING', 'Parklaan 7', '03-444-444', 'LOW', false);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('NightVet Center', 'Brussels', 'VET', 'Avenue 1', '02-555-555', 'HIGH', true);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('Paw Spa Leuven', 'Leuven', 'GROOMING', 'Bondgenotenlaan 3', '016-666-666', 'MID', false);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('PetWorld Gent', 'Gent', 'PETSHOP', 'Stationstraat 12', '09-777-777', 'LOW', false);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('Cat Behavior Class', 'Leuven', 'TRAINING', 'Schoolstraat 9', '016-888-888', 'MID', false);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('24h Vet Antwerp', 'Antwerp', 'VET', 'Ringlaan 22', '03-999-999', 'HIGH', true);

INSERT INTO service_provider (name, city, type, address, phone, price_category, emergency_service)
VALUES ('Tiny Tails Groom', 'Brussels', 'GROOMING', 'Cantersteen 4', '02-101-010', 'LOW', false);