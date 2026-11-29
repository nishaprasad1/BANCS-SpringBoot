import api from "../api/api";

export const createInstrument = (instrument) =>
    api.post("/instrument/create", instrument);

export const updateInstrument = (instrument) =>
    api.put("/instrument/modify", instrument);

export const searchInstrument = (shortName) =>
    api.get(`/instrument/search?shrtName=${shortName}`);

export const getAllInstruments = () =>
    api.get("/instrument/all");