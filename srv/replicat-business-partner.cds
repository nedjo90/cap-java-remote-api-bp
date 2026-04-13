using { replicat.businesspartner as bp } from '../db/schema';

service ReplicatBusinessPartner @(requires: 'any') {

    entity BusinessPartner as projection on bp.A_BusinessPartner;

}