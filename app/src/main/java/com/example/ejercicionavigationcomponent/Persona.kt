package com.example.ejercicionavigationcomponent

import android.os.Parcel
import android.os.Parcelable

data class Persona (val nombre: String?, val apellidos: String?, val telefono: String?) : Parcelable{

    constructor(parcel: Parcel):this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    )

    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(nombre)
        dest.writeString(apellidos)
        dest.writeString(telefono)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Persona>{
        override fun createFromParcel(source: Parcel): Persona = Persona(source)
        override fun newArray(size: Int): Array<out Persona?> = arrayOfNulls(size)
    }
}